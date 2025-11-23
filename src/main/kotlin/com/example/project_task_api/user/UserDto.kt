package com.example.project_task_api.user

import org.jetbrains.exposed.dao.id.EntityID

data class SignUpRequest(
    val email: String,
    val password: String,
    val name: String,
)

data class UserResponse(
    val id: Long,
    val email: String,
    val name: String,
)

data class RawUser(
    val id: Long,
    val email: String,
    val passwordHash: String,
    val name: String
)