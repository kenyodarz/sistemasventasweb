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
    private lateinit var jwtService: JwtService
    private lateinit var controller: AuthController

    @BeforeEach
    fun setUp() {
        empleadoRepository = mock(EmpleadoRepository::class.java)
        jwtService = JwtService(
            "d16a249613a9969aca19846263698f0223eeccf0e64bd62284bac665671fcb17",
            86_400_000L
        )
        controller = AuthController(empleadoRepository, BCryptPasswordEncoder(), jwtService)
    }

    @Test
    fun `login exitoso responde 200 OK con Bearer JWT`() {
        val empleado = Empleado(idEmpleado = 1, dni = "123", nombres = "Pedro", user = "emp01")
        `when`(empleadoRepository.findEmpleadoByUserAndDni("emp01", "123")).thenReturn(empleado)

        val response = controller.login(LoginRequest("emp01", "123"))

        assertEquals(HttpStatus.OK, response.statusCode)
        val body = response.body as LoginResponse
        assertEquals("emp01", body.username)
        assertEquals("Bearer", body.type)
        assertEquals("emp01", jwtService.extractUsername(body.token))
    }

    @Test
    fun `login invalido responde 401 Unauthorized con ProblemDetail`() {
        `when`(empleadoRepository.findEmpleadoByUserAndDni("emp01", "mal")).thenReturn(null)

        val response = controller.login(LoginRequest("emp01", "mal"))

        assertEquals(HttpStatus.UNAUTHORIZED, response.statusCode)
        val body = response.body as ProblemDetail
        assertEquals("No autorizado", body.title)
        assertEquals("Credenciales inválidas", body.detail)
    }
}
