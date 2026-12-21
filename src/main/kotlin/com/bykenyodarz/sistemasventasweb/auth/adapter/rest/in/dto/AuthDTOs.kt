package com.bykenyodarz.sistemasventasweb.auth.adapter.rest.`in`.dto

import jakarta.validation.constraints.NotBlank

/**
 * Solicitud HTTP de autenticación (`POST /api/auth/login`).
 */
data class LoginRequest(
    @field:NotBlank
    val username: String,

    @field:NotBlank
    val password: String
)

/**
 * Respuesta HTTP con el token JWT emitido tras autenticarse correctamente.
 */
data class LoginResponse(
    val token: String,
    val type: String = "Bearer",
    val username: String,
    val expiresInMs: Long,
    val idEmpleado: Int? = null,
    val nombres: String? = null
)
