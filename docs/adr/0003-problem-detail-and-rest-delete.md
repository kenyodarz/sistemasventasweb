# ADR-0003: Manejo global de errores con `ProblemDetail` y adopción de `DELETE /{id}`

*   **Estado**: Aceptado
*   **Ámbito**: API REST (Backend y Frontend)

## Contexto
La API carecía de un manejador global de excepciones estandarizado y utilizaba `GET /delete/{id}` para eliminar recursos, incumpliendo la semántica HTTP.

## Decisión
1. Añadir `GlobalExceptionHandler` (`@RestControllerAdvice`) respondiendo `ProblemDetail` (RFC 9457) con `title`, `status`, `detail`, `timestamp` y `errors` (cuando aplica).
2. Incorporar `@DeleteMapping("/{id}")` en `AbstractGenericRestController` y migrar `CommonService.delete(id)` en el frontend a `DELETE`.
3. Mantener temporalmente `GET /delete/{id}` marcado como `@Deprecated` para compatibilidad con consumidores antiguos.

## Consecuencias
*   **Positivas**: respuestas de error consistentes, mejor adherencia a estándares REST y migración sin rupturas para clientes externos.
*   **Compromisos**: `GET /delete/{id}` debe retirarse en una versión futura una vez confirmado que ningún consumidor externo lo utiliza.
