package com.example.project_task_api.auth

import io.jsonwebtoken.Jwts
import io.jsonwebtoken.SignatureAlgorithm
import io.jsonwebtoken.security.Keys
import org.jetbrains.exposed.dao.id.EntityID
import org.springframework.stereotype.Component
import java.util.Date

@Component
class JwtTokenProvider {

    private val secretKey = Keys.secretKeyFor(SignatureAlgorithm.HS256)
    private val accessTokenValidityInMillis = 1000L * 60L * 60L // 1 hour

    fun generateAccessToken(userId: Long, email: String): String {
        val now = Date()
        val expiration = Date(now.time + accessTokenValidityInMillis)

        return Jwts.builder()
            .setSubject(userId.toString())
            .claim("email", email)
            .setIssuedAt(now)
            .setExpiration(expiration)
            .signWith(secretKey)
            .compact()
    }

    fun getUserIdFromToken(token: String): Long {
        val claims = Jwts.parserBuilder()
            .setSigningKey(secretKey)
            .build()
            .parseClaimsJws(token)
        return claims.body.subject.toLong()
    }

    fun getEmailFromToken(token: String): String {
        val claims = Jwts.parserBuilder()
            .setSigningKey(secretKey)
            .build()
            .parseClaimsJws(token)
            .body

        return claims["email"] as String
    }

}