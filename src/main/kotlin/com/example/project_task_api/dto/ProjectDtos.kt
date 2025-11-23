package com.example.project_task_api.dto

import org.springframework.security.core.GrantedAuthority
import org.springframework.security.core.userdetails.UserDetails
import java.time.LocalDateTime

data class CreateProjectRequest(
    val title: String,
    val description: String?
)

data class UpdateProjectRequest(
    val title: String,
    val description: String?
)

data class ProjectResponse(
    val id: Long,
    val userId: Long,
    val title: String,
    val description: String?,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
)

data class CustomUserPrincipal(
    val id: Long,
    val email: String
) : UserDetails {

    override fun getAuthorities() = emptyList<GrantedAuthority>()

    override fun getPassword(): String = ""

    override fun getUsername(): String = email

    override fun isAccountNonExpired() = true
    override fun isAccountNonLocked() = true
    override fun isCredentialsNonExpired() = true
    override fun isEnabled() = true
}