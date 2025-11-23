package com.example.project_task_api.jwt

import com.example.project_task_api.auth.JwtTokenProvider
import com.example.project_task_api.dto.CustomUserPrincipal
import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.core.userdetails.User
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter

@Component
class JwtAuthenticationFilter(
    private val jwtTokenProvider: JwtTokenProvider
) : OncePerRequestFilter() {

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {
        val header = request.getHeader("Authorization")

        if (header != null && header.startsWith("Bearer ")) {
            val token = header.substring(7)

            try {
                val userId = jwtTokenProvider.getUserIdFromToken(token)
                val email = jwtTokenProvider.getEmailFromToken(token)

                val principal = CustomUserPrincipal(
                    id = userId,
                    email = email
                )

                val auth = UsernamePasswordAuthenticationToken(
                    principal,   // 절대 userId 넣으면 안 됨!
                    null,
                    emptyList()
                )
                println("[JWT FILTER] Authorization Header = $header")
                println("[JWT FILTER] Token Valid? userId = $userId")
                println("[JWT FILTER] Authentication Set = ${SecurityContextHolder.getContext().authentication}")
                auth.details = WebAuthenticationDetailsSource().buildDetails(request)
                SecurityContextHolder.getContext().authentication = auth

            } catch (_: Exception) {
            }
        }

        filterChain.doFilter(request, response)
    }

    override fun shouldNotFilter(request: HttpServletRequest): Boolean {
        val uri = request.requestURI
        return uri.startsWith("/auth")
    }
}
