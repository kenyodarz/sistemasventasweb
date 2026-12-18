package com.bykenyodarz.sistemasventasweb.auth.service

import io.jsonwebtoken.JwtException
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import java.nio.charset.StandardCharsets
import java.util.Date
import javax.crypto.SecretKey

/**
 * Servicio encargado de generar, firmar y validar tokens JWT con algoritmo HMAC-SHA.
 *
 * Lee la clave secreta y el tiempo de expiración desde las propiedades `CDM.app.*`
 * (parametrizadas por variables de entorno `JWT_SECRET` y `JWT_EXPIRATION_MS`).
 */
@Service
class JwtService(
    @Value("\${CDM.app.jwtSecret}") private val jwtSecret: String,
    @Value("\${CDM.app.jwtExpirationMs:86400000}") val jwtExpirationMs: Long
) {

    private val signingKey: SecretKey by lazy {
        require(jwtSecret.toByteArray(StandardCharsets.UTF_8).size >= 32) {
            "JWT_SECRET debe tener al menos 32 bytes para firma HMAC-SHA256"
        }
        Keys.hmacShaKeyFor(jwtSecret.toByteArray(StandardCharsets.UTF_8))
    }

    /**
     * Genera un JWT firmado cuyo `subject` es el nombre de usuario autenticado.
     */
    fun generateToken(username: String): String {
        val now = Date()
        val expiry = Date(now.time + jwtExpirationMs)
        return Jwts.builder()
            .subject(username)
            .issuedAt(now)
            .expiration(expiry)
            .signWith(signingKey)
            .compact()
    }

    /**
     * Extrae el `subject` (nombre de usuario) de un token JWT válido.
     */
    fun extractUsername(token: String): String {
        return Jwts.parser()
            .verifyWith(signingKey)
            .build()
            .parseSignedClaims(token)
            .payload
            .subject
    }

    /**
     * Verifica firma y expiración del token JWT sin propagar excepciones de parseo.
     */
    fun isTokenValid(token: String): Boolean {
        return try {
            val claims = Jwts.parser()
                .verifyWith(signingKey)
                .build()
                .parseSignedClaims(token)
                .payload
            claims.expiration.after(Date())
        } catch (_: JwtException) {
            false
        } catch (_: IllegalArgumentException) {
            false
        }
    }
}
