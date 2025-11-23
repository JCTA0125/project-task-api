package com.example.project_task_api.dto

import java.time.LocalDateTime

data class CreateTagRequest(
    val name: String
)

data class TagResponse(
    val id: Long,
    val name: String,
    val createdAt: LocalDateTime
)

