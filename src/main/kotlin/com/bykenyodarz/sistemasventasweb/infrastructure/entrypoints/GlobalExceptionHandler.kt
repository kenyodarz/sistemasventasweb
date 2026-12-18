package com.bykenyodarz.sistemasventasweb.infrastructure.entrypoints

import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ProblemDetail
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import java.time.Instant

/**
 * Manejador global de errores para toda la API REST.
 *
 * En lugar de repetir bloques `try/catch` en cada controlador, esta clase captura excepciones
 * comunes y las transforma en respuestas JSON estándar [ProblemDetail] (RFC 9457), con título,
 * estado HTTP, detalle y marca de tiempo.
 */
@RestControllerAdvice
class GlobalExceptionHandler {

    private val logger = LoggerFactory.getLogger(GlobalExceptionHandler::class.java)

    /**
     * Captura errores de validación de campos (`@Valid`) cuando no se maneja un `BindingResult`.
     *
     * @param ex Excepción lanzada por Spring al detectar campos inválidos.
     * @return Respuesta `400 Bad Request` con un [ProblemDetail] y el mapa `errors`.
     */
    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidationErrors(ex: MethodArgumentNotValidException): ResponseEntity<ProblemDetail> {
        val fieldErrors = ex.bindingResult.fieldErrors.associate { err ->
            err.field to "El campo ${err.field} ${err.defaultMessage}"
        }
        val problem = ProblemDetail.forStatusAndDetail(
            HttpStatus.BAD_REQUEST,
            "La solicitud contiene errores de validación"
        ).apply {
            title = "Error de validación"
            setProperty("timestamp", Instant.now())
            setProperty("errors", fieldErrors)
        }
        return ResponseEntity.badRequest().body(problem)
    }

    @ExceptionHandler(NoSuchElementException::class)
    fun handleNotFound(ex: NoSuchElementException): ResponseEntity<ProblemDetail> {
        val problem = ProblemDetail.forStatusAndDetail(
            HttpStatus.NOT_FOUND,
            ex.message ?: "Recurso no encontrado"
        ).apply {
            title = "Recurso no encontrado"
            setProperty("timestamp", Instant.now())
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(problem)
    }

    @ExceptionHandler(IllegalArgumentException::class)
    fun handleBadRequest(ex: IllegalArgumentException): ResponseEntity<ProblemDetail> {
        val problem = ProblemDetail.forStatusAndDetail(
            HttpStatus.BAD_REQUEST,
            ex.message ?: "Argumento inválido"
        ).apply {
            title = "Solicitud inválida"
            setProperty("timestamp", Instant.now())
        }
        return ResponseEntity.badRequest().body(problem)
    }

    @ExceptionHandler(Exception::class)
    fun handleUnexpectedException(ex: Exception): ResponseEntity<ProblemDetail> {
        logger.error("Error no controlado en la API", ex)
        val problem = ProblemDetail.forStatusAndDetail(
            HttpStatus.INTERNAL_SERVER_ERROR,
            "Ocurrió un error interno inesperado"
        ).apply {
            title = "Error interno del servidor"
            setProperty("timestamp", Instant.now())
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(problem)
    }
}
