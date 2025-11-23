package com.example.project_task_api.auth

import com.example.project_task_api.user.UserRepository
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

@Service
class AuthService(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtTokenProvider: JwtTokenProvider
) {

    fun login(request: LoginRequest): LoginResponse {

        val user = userRepository.findRawUserByEmail(request.email)
            ?: throw IllegalArgumentException("존재하지 않는 이메일입니다.")

        if (!passwordEncoder.matches(request.password, user.passwordHash)) {
            throw IllegalArgumentException("비밀번호가 틀렸습니다.")
        }

        val token = jwtTokenProvider.generateAccessToken(user.id, user.email)
        return LoginResponse(accessToken = token)
    }
}