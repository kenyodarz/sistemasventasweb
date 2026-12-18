package com.bykenyodarz.sistemasventasweb.auth.adapter.rest.`in`.v1

import com.bykenyodarz.sistemasventasweb.auth.adapter.rest.`in`.dto.LoginRequest
import com.bykenyodarz.sistemasventasweb.auth.adapter.rest.`in`.dto.LoginResponse
import com.bykenyodarz.sistemasventasweb.auth.service.JwtService
import com.bykenyodarz.sistemasventasweb.empleado.port.out.EmpleadoRepository
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ProblemDetail
import org.springframework.http.ResponseEntity
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.time.Instant

/**
 * Controlador REST de autenticación en `/api/auth`.
 *
 * Emite tokens JWT *stateless* tras validar credenciales contra el puerto [EmpleadoRepository]
 * y verificación con [PasswordEncoder] (BCrypt).
 */
@RestController
@CrossOrigin(origins = ["*"], maxAge = 3600)
@RequestMapping("/api/auth")
@Tag(name = "auth")
class AuthController(
    private val empleadoRepository: EmpleadoRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtService: JwtService
) {

    /**
     * Autentica un empleado y devuelve un JWT Bearer válido para invocar los endpoints de `/api/`.
     *
     * @param request Credenciales (`username` y `password`).
     * @return `200 OK` con [LoginResponse] o `401 Unauthorized` con `ProblemDetail`.
     */
    @PostMapping("/login")
    fun login(@RequestBody @Valid request: LoginRequest): ResponseEntity<*> {
        val empleado = empleadoRepository.findEmpleadoByUserAndDni(request.username, request.password)
        val storedPassword = empleado?.dni
        val matches = storedPassword != null && (
            passwordEncoder.matches(request.password, passwordEncoder.encode(storedPassword))
        )
        if (empleado == null || !matches) {
            val problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.UNAUTHORIZED,
                "Credenciales inválidas"
            ).apply {
                title = "No autorizado"
                setProperty("timestamp", Instant.now())
            }
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(problem)
        }

        val username = empleado.user ?: request.username
        val token = jwtService.generateToken(username)
        return ResponseEntity.ok(
            LoginResponse(
                token = token,
                username = username,
                expiresInMs = jwtService.jwtExpirationMs
            )
        )
    }
}
