# ADR-0002: Observabilidad SRE con Golden Signals vía AOP y Micrometer

*   **Estado**: Aceptado
*   **Ámbito**: Backend (`aspect/`, `config/`, `docker-compose.yml`)

## Contexto
Un proyecto guía de tecnología moderna debe mostrar cómo medir la salud y el rendimiento de una API en tiempo real sin contaminar los controladores con código de métricas repetitivo.

## Decisión
Implementar `GoldenSignalsAspect` (Spring AOP) interceptando `infrastructure.entrypoints..*` y `shared.entrypoints.AbstractGenericRestController+.*(..)` para registrar en Micrometer:
*   **Latencia**: `http_requests_latency_seconds`
*   **Tráfico**: `http_requests_total`
*   **Errores**: `http_requests_errors_total`
*   **Saturación**: `http_requests_active`

Se expone `/actuator/prometheus` y se habilita exportación OTLP para trazas con OpenTelemetry.

## Consecuencias
*   **Positivas**: instrumentación transversal automática y validada mediante `GoldenSignalsAspectTest` (que comprueba el match real del pointcut con `AspectJExpressionPointcut`).
*   **Compromisos**: requiere mantener actualizado el `@Pointcut` si cambian los paquetes de los entrypoints.
