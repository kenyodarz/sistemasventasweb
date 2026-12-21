package com.bykenyodarz.sistemasventasweb.auth.adapter.rest.`in`.v1

import com.bykenyodarz.sistemasventasweb.auth.adapter.rest.`in`.dto.LoginRequest
import com.bykenyodarz.sistemasventasweb.auth.adapter.rest.`in`.dto.LoginResponse
import com.bykenyodarz.sistemasventasweb.auth.service.JwtService
import com.bykenyodarz.sistemasventasweb.empleado.domain.Empleado
import com.bykenyodarz.sistemasventasweb.empleado.port.out.EmpleadoRepository
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`
import org.springframework.http.HttpStatus
import org.springframework.http.ProblemDetail
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder

class AuthControllerTest {

    private lateinit var empleadoRepository: EmpleadoRepository
    private lateinit var passwordEncoder: BCryptPasswordEncoder
    private lateinit var jwtService: JwtService
    private lateinit var controller: AuthController

    @BeforeEach
    fun setUp() {
        empleadoRepository = mock(EmpleadoRepository::class.java)
        passwordEncoder = BCryptPasswordEncoder()
        jwtService = JwtService(
            "test-only-signing-key-with-at-least-32-bytes-length",
            86_400_000L
        )
        controller = AuthController(empleadoRepository, passwordEncoder, jwtService)
    }

    @Test
    fun `login exitoso responde 200 OK con Bearer JWT`() {
        val hash = passwordEncoder.encode("miClaveSegura")
        val empleado = Empleado(idEmpleado = 1, dni = "123", nombres = "Pedro", user = "emp01", passwordHash = hash)
        `when`(empleadoRepository.findByUser("emp01")).thenReturn(empleado)

        val response = controller.login(LoginRequest("emp01", "miClaveSegura"))

        assertEquals(HttpStatus.OK, response.statusCode)
        val body = response.body as LoginResponse
        assertEquals("emp01", body.username)
        assertEquals("Bearer", body.type)
        assertEquals(1, body.idEmpleado)
        assertEquals("Pedro", body.nombres)
        assertEquals("emp01", jwtService.extractUsername(body.token))
    }

    @Test
    fun `login con password incorrecto responde 401 Unauthorized con ProblemDetail`() {
        val hash = passwordEncoder.encode("miClaveSegura")
        val empleado = Empleado(idEmpleado = 1, dni = "123", nombres = "Pedro", user = "emp01", passwordHash = hash)
        `when`(empleadoRepository.findByUser("emp01")).thenReturn(empleado)

        val response = controller.login(LoginRequest("emp01", "claveIncorrecta"))

        assertEquals(HttpStatus.UNAUTHORIZED, response.statusCode)
        val body = response.body as ProblemDetail
        assertEquals("No autorizado", body.title)
        assertEquals("Credenciales inválidas", body.detail)
    }

    @Test
    fun `login con usuario inexistente responde 401 Unauthorized con ProblemDetail`() {
        `when`(empleadoRepository.findByUser("desconocido")).thenReturn(null)

        val response = controller.login(LoginRequest("desconocido", "123"))

        assertEquals(HttpStatus.UNAUTHORIZED, response.statusCode)
        val body = response.body as ProblemDetail
        assertEquals("No autorizado", body.title)
        assertEquals("Credenciales inválidas", body.detail)
    }
}
