package com.bykenyodarz.sistemasventasweb.aspect

import com.bykenyodarz.sistemasventasweb.cliente.adapter.rest.`in`.v1.ClienteRestController
import com.bykenyodarz.sistemasventasweb.venta.adapter.rest.`in`.v1.VentasRestController
import com.bykenyodarz.sistemasventasweb.shared.entrypoints.AbstractGenericRestController
import io.micrometer.core.instrument.simple.SimpleMeterRegistry
import org.aspectj.lang.ProceedingJoinPoint
import org.aspectj.lang.Signature
import org.aspectj.lang.annotation.Pointcut
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`
import org.springframework.aop.aspectj.AspectJExpressionPointcut
import org.springframework.http.ResponseEntity
import org.springframework.mock.web.MockHttpServletRequest
import org.springframework.web.context.request.RequestContextHolder
import org.springframework.web.context.request.ServletRequestAttributes

class GoldenSignalsAspectTest {

    private lateinit var registry: SimpleMeterRegistry
    private lateinit var aspect: GoldenSignalsAspect

    @BeforeEach
    fun setUp() {
        registry = SimpleMeterRegistry()
        aspect = GoldenSignalsAspect(registry)
    }

    @AfterEach
    fun tearDown() {
        RequestContextHolder.resetRequestAttributes()
    }

    @Test
    fun `pointcut coincide con controladores hexagonales y metodos genericos`() {
        val pointcutAnnotation = GoldenSignalsAspect::class.java
            .getDeclaredMethod("controllerMethods")
            .getAnnotation(Pointcut::class.java)
        assertNotNull(pointcutAnnotation)

        val pointcut = AspectJExpressionPointcut()
        pointcut.expression = pointcutAnnotation.value

        val validarMethod = ClienteRestController::class.java.getMethod("findByDni", String::class.java)
        val serieMethod = VentasRestController::class.java.getMethod("obtenerNumeroSerie")
        val getAllMethod = AbstractGenericRestController::class.java.getMethod("getAll")

        assertTrue(pointcut.matches(validarMethod, ClienteRestController::class.java))
        assertTrue(pointcut.matches(serieMethod, VentasRestController::class.java))
        assertTrue(pointcut.matches(getAllMethod, ClienteRestController::class.java))
    }

    @Test
    fun `registra trafico, latencia y saturacion en respuesta exitosa`() {
        val request = MockHttpServletRequest("GET", "/api/clientes/all")
        RequestContextHolder.setRequestAttributes(ServletRequestAttributes(request))

        val joinPoint = mock(ProceedingJoinPoint::class.java)
        `when`(joinPoint.proceed()).thenReturn(ResponseEntity.ok("ok"))

        val result = aspect.monitorGoldenSignals(joinPoint)

        assertEquals(ResponseEntity.ok("ok"), result)
        assertEquals(
            1.0,
            registry.get("http_requests_total")
                .tag("uri", "/api/clientes/all")
                .tag("method", "GET")
                .tag("status", "200")
                .counter()
                .count()
        )
        assertEquals(
            1L,
            registry.get("http_requests_latency_seconds")
                .tag("uri", "/api/clientes/all")
                .tag("method", "GET")
                .timer()
                .count()
        )
        assertEquals(
            0.0,
            registry.get("http_requests_active")
                .tag("uri", "/api/clientes/all")
                .tag("method", "GET")
                .gauge()
                .value()
        )
    }

    @Test
    fun `registra error, trafico 500 y libera saturacion cuando lanza excepcion`() {
        val joinPoint = mock(ProceedingJoinPoint::class.java)
        val signature = mock(Signature::class.java)
        `when`(signature.declaringType).thenReturn(ClienteRestController::class.java)
        `when`(signature.name).thenReturn("findByDni")
        `when`(joinPoint.signature).thenReturn(signature)
        `when`(joinPoint.proceed()).thenThrow(RuntimeException("fallo de prueba"))

        assertThrows(RuntimeException::class.java) {
            aspect.monitorGoldenSignals(joinPoint)
        }

        assertEquals(
            1.0,
            registry.get("http_requests_errors_total")
                .tag("uri", "ClienteRestController")
                .tag("method", "findByDni")
                .tag("exception", "RuntimeException")
                .counter()
                .count()
        )
        assertEquals(
            1.0,
            registry.get("http_requests_total")
                .tag("uri", "ClienteRestController")
                .tag("method", "findByDni")
                .tag("status", "500")
                .counter()
                .count()
        )
        assertEquals(
            0.0,
            registry.get("http_requests_active")
                .tag("uri", "ClienteRestController")
                .tag("method", "findByDni")
                .gauge()
                .value()
        )
    }

    @Test
    fun `registra trafico 400 sin incrementar errores 5xx ante IllegalArgumentException`() {
        val joinPoint = mock(ProceedingJoinPoint::class.java)
        val signature = mock(Signature::class.java)
        `when`(signature.declaringType).thenReturn(ClienteRestController::class.java)
        `when`(signature.name).thenReturn("findByDni")
        `when`(joinPoint.signature).thenReturn(signature)
        `when`(joinPoint.proceed()).thenThrow(IllegalArgumentException("stock insuficiente"))

        assertThrows(IllegalArgumentException::class.java) {
            aspect.monitorGoldenSignals(joinPoint)
        }

        assertEquals(
            1.0,
            registry.get("http_requests_total")
                .tag("uri", "ClienteRestController")
                .tag("method", "findByDni")
                .tag("status", "400")
                .counter()
                .count()
        )
        assertEquals(0.0, registry.find("http_requests_errors_total").counter()?.count() ?: 0.0)
    }
}
