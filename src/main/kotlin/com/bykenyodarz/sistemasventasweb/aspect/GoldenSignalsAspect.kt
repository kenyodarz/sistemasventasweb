package com.bykenyodarz.sistemasventasweb.aspect

import io.micrometer.core.instrument.Counter
import io.micrometer.core.instrument.Gauge
import io.micrometer.core.instrument.MeterRegistry
import io.micrometer.core.instrument.Timer
import org.aspectj.lang.ProceedingJoinPoint
import org.aspectj.lang.annotation.Around
import org.aspectj.lang.annotation.Aspect
import org.aspectj.lang.annotation.Pointcut
import org.springframework.stereotype.Component
import org.springframework.web.context.request.RequestContextHolder
import org.springframework.web.context.request.ServletRequestAttributes
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger

/**
 * Aspecto AOP encargado de medir automáticamente las **4 Golden Signals** (SRE) en cada llamada
 * a los controladores REST del proyecto, sin ensuciar el código de negocio con lógica de métricas:
 *
 * 1. **Latencia**: cuánto tarda cada petición (`http_requests_latency_seconds`).
 * 2. **Errores**: cuántas peticiones lanzan excepciones (`http_requests_errors_total`).
 * 3. **Tráfico**: cuántas peticiones se atienden (`http_requests_total`).
 * 4. **Saturación**: cuántas peticiones se ejecutan al mismo tiempo (`http_requests_active`).
 *
 * @property registry Registro de Micrometer donde se publican las métricas hacia Prometheus.
 */
@Aspect
@Component
class GoldenSignalsAspect(private val registry: MeterRegistry) {

    private val activeRequests = ConcurrentHashMap<String, AtomicInteger>()

    /**
     * Define qué métodos serán interceptados: cualquier clase dentro de `..adapter.rest.in..*`
     * o que herede de [AbstractGenericRestController].
     */
    @Pointcut("within(com.bykenyodarz.sistemasventasweb..adapter.rest.in..*) || execution(* com.bykenyodarz.sistemasventasweb.shared.entrypoints.AbstractGenericRestController+.*(..))")
    fun controllerMethods() {}

    /**
     * Envuelve la ejecución de cada endpoint para medir tiempo, errores, tráfico y concurrencia.
     *
     * @param joinPoint Punto de ejecución del método del controlador interceptado.
     * @return El mismo resultado que devuelve el controlador original.
     * @throws Throwable Vuelve a lanzar cualquier excepción tras registrarla en las métricas.
     */
    @Around("controllerMethods()")
    fun monitorGoldenSignals(joinPoint: ProceedingJoinPoint): Any? {
        val request = (RequestContextHolder.getRequestAttributes() as? ServletRequestAttributes)?.request
        val uri = request?.requestURI ?: joinPoint.signature.declaringType.simpleName
        val method = request?.method ?: joinPoint.signature.name

        // 4. Saturación (Peticiones activas concurrentes)
        val activeCount = getOrCreateActiveRequestGauge(uri, method)
        activeCount.incrementAndGet()

        val startTime = System.nanoTime()
        var status = "2xx" // Default status class
        var exceptionName = "none"

        try {
            val result = joinPoint.proceed()
            // Intentar resolver el código de estado HTTP exacto
            if (result is org.springframework.http.ResponseEntity<*>) {
                status = "${result.statusCode.value()}"
            }
            return result
        } catch (ex: Throwable) {
            status = when (ex) {
                is IllegalArgumentException -> "400"
                is NoSuchElementException -> "404"
                else -> "500"
            }
            exceptionName = ex.javaClass.simpleName

            // 2. Errores (Conteo de fallos) — solo errores 5xx de servidor
            if (status == "500") {
                Counter.builder("http_requests_errors_total")
                    .description("Total number of errors encountered during requests")
                    .tag("uri", uri)
                    .tag("method", method)
                    .tag("exception", exceptionName)
                    .register(registry)
                    .increment()
            }

            throw ex
        } finally {
            val duration = System.nanoTime() - startTime
            activeCount.decrementAndGet()

            // 1. Latencia (Tiempo de ejecución)
            Timer.builder("http_requests_latency_seconds")
                .description("Time taken to process the HTTP request")
                .tag("uri", uri)
                .tag("method", method)
                .register(registry)
                .record(duration, TimeUnit.NANOSECONDS)

            // 3. Tráfico (Total de peticiones procesadas)
            Counter.builder("http_requests_total")
                .description("Total number of HTTP requests processed")
                .tag("uri", uri)
                .tag("method", method)
                .tag("status", status)
                .register(registry)
                .increment()
        }
    }

    private fun getOrCreateActiveRequestGauge(uri: String, method: String): AtomicInteger {
        val key = "$method:$uri"
        return activeRequests.computeIfAbsent(key) {
            val atomicValue = AtomicInteger(0)
            Gauge.builder("http_requests_active", { atomicValue.get().toDouble() })
                .description("Number of concurrent active requests representing saturation")
                .tag("uri", uri)
                .tag("method", method)
                .register(registry)
            atomicValue
        }
    }
}
