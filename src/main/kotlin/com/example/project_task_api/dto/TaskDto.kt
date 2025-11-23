package com.example.project_task_api.dto

import com.example.project_task_api.db.TaskStatus
import java.time.LocalDateTime

data class CreateTaskRequest(
    val title: String,
    val description: String? = null,
    val status: TaskStatus? = null,
    val priority: Short? = null,
    val dueDate: LocalDateTime? = null,
    val tagIds: List<Long>? = null
)

data class UpdateTaskRequest(
    val title: String?,
    val description: String?,
    val status: TaskStatus?,
    val priority: Short?,
    val dueDate: LocalDateTime?,
    val tagIds: List<Long>?
)

data class TaskResponse(
    val id: Long,
    val projectId: Long,
    val title: String,
    val description: String?,
    val status: TaskStatus,
    val priority: Short,
    val dueDate: LocalDateTime?,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
    val tags: List<TagResponse> = emptyList()
)