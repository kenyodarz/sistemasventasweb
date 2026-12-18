package com.bykenyodarz.sistemasventasweb.infrastructure.entrypoints

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Test
import org.springframework.core.MethodParameter
import org.springframework.http.HttpStatus
import org.springframework.validation.BeanPropertyBindingResult
import org.springframework.validation.FieldError
import org.springframework.web.bind.MethodArgumentNotValidException

class GlobalExceptionHandlerTest {

    private val handler = GlobalExceptionHandler()

    private fun dummyMethod(value: String) = value

    @Test
    fun `maneja errores de validacion devolviendo ProblemDetail 400`() {
        val bindingResult = BeanPropertyBindingResult(Any(), "request")
        bindingResult.addError(FieldError("request", "dni", "no debe estar vacío"))

        val method = this::class.java.getDeclaredMethod("dummyMethod", String::class.java)
        val exception = MethodArgumentNotValidException(MethodParameter(method, 0), bindingResult)

        val response = handler.handleValidationErrors(exception)

        assertEquals(HttpStatus.BAD_REQUEST, response.statusCode)
        val body = response.body
        assertNotNull(body)
        assertEquals("Error de validación", body?.title)
        @Suppress("UNCHECKED_CAST")
        val errors = body?.properties?.get("errors") as Map<String, String>
        assertEquals("El campo dni no debe estar vacío", errors["dni"])
        assertNotNull(body.properties?.get("timestamp"))
    }

    @Test
    fun `maneja NoSuchElementException devolviendo ProblemDetail 404`() {
        val response = handler.handleNotFound(NoSuchElementException("Cliente no encontrado"))

        assertEquals(HttpStatus.NOT_FOUND, response.statusCode)
        assertEquals("Recurso no encontrado", response.body?.title)
        assertEquals("Cliente no encontrado", response.body?.detail)
        assertNotNull(response.body?.properties?.get("timestamp"))
    }

    @Test
    fun `maneja IllegalArgumentException devolviendo ProblemDetail 400`() {
        val response = handler.handleBadRequest(IllegalArgumentException("Stock insuficiente"))

        assertEquals(HttpStatus.BAD_REQUEST, response.statusCode)
        assertEquals("Solicitud inválida", response.body?.title)
        assertEquals("Stock insuficiente", response.body?.detail)
        assertNotNull(response.body?.properties?.get("timestamp"))
    }

    @Test
    fun `maneja excepcion inesperada devolviendo ProblemDetail 500`() {
        val response = handler.handleUnexpectedException(RuntimeException("fallo interno"))

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.statusCode)
        assertEquals("Error interno del servidor", response.body?.title)
        assertEquals("Ocurrió un error interno inesperado", response.body?.detail)
        assertNotNull(response.body?.properties?.get("timestamp"))
    }
}
