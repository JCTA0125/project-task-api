package com.example.project_task_api.db

import com.example.project_task_api.dto.ProjectResponse
import com.example.project_task_api.dto.TagResponse
import com.example.project_task_api.dto.TaskResponse
import org.jetbrains.exposed.sql.ResultRow
import org.jetbrains.exposed.sql.javatime.CurrentDateTime
import org.jetbrains.exposed.sql.statements.UpdateBuilder

fun UpdateBuilder<*>.touch(table: BaseTable) {
    this[table.updatedAt] = CurrentDateTime
}

fun ResultRow.toProjectResponse(): ProjectResponse {
    return ProjectResponse(
        id = this[Projects.id].value,
        userId = this[Projects.userId],
        title = this[Projects.title],
        description = this[Projects.description],
        createdAt = this[Projects.createdAt],
        updatedAt = this[Projects.updatedAt]
    )
}

fun ResultRow.toTaskResponse(tags: List<TagResponse>): TaskResponse {
    return TaskResponse(
        id = this[Tasks.id].value,
        projectId = this[Tasks.projectId],
        title = this[Tasks.title],
        description = this[Tasks.description],
        status = this[Tasks.status],
        priority = this[Tasks.priority],
        dueDate = this[Tasks.dueDate],
        createdAt = this[Tasks.createdAt],
        updatedAt = this[Tasks.updatedAt],
        tags = tags
    )
}

fun ResultRow.toTagResponse() = TagResponse(
    id = this[Tags.id].value,
    name = this[Tags.name],
    createdAt = this[Tags.createdAt]
)