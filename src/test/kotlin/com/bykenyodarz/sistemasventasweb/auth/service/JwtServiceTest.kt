package com.bykenyodarz.sistemasventasweb.auth.service

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class JwtServiceTest {

    private val secret = "d16a249613a9969aca19846263698f0223eeccf0e64bd62284bac665671fcb17"

    @Test
    fun `genera token valido y extrae username correctamente`() {
        val jwtService = JwtService(secret, 60_000L)

        val token = jwtService.generateToken("emp01")

        assertTrue(jwtService.isTokenValid(token))
        assertEquals("emp01", jwtService.extractUsername(token))
    }

    @Test
    fun `rechaza token manipulado o malformado`() {
        val jwtService = JwtService(secret, 60_000L)

        assertFalse(jwtService.isTokenValid("token.invalido.firma"))
    }

    @Test
    fun `rechaza clave secreta menor a 32 bytes`() {
        val jwtService = JwtService("clave-corta", 60_000L)

        assertThrows(IllegalArgumentException::class.java) {
            jwtService.generateToken("emp01")
        }
    }
}
