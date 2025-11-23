package com.example.project_task_api.user

import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

@Service
class UserService(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder
) {

    fun signUp(request: SignUpRequest): UserResponse {
        if (userRepository.findByEmail(request.email) != null) {
            throw IllegalArgumentException("이미 존재하는 이메일입니다.")
        }

        val hashedPassword = passwordEncoder.encode(request.password)
        return userRepository.saveUser(request.email, hashedPassword, request.name)
    }
}