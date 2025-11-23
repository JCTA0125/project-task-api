package com.example.project_task_api.repository

import com.example.project_task_api.db.Projects
import com.example.project_task_api.db.toProjectResponse
import com.example.project_task_api.dto.CreateProjectRequest
import com.example.project_task_api.dto.ProjectResponse
import com.example.project_task_api.dto.UpdateProjectRequest
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insertAndGetId
import org.jetbrains.exposed.sql.select
import org.jetbrains.exposed.sql.transactions.transaction
import org.jetbrains.exposed.sql.update
import org.springframework.stereotype.Repository
import java.time.LocalDateTime

@Repository
class ProjectRepository {

    fun create(userId: Long, req: CreateProjectRequest): ProjectResponse {
        val id = transaction {
            Projects.insertAndGetId { row ->
                row[Projects.userId] = userId
                row[Projects.title] = req.title
                row[Projects.description] = req.description
            }.value
        }

        return findById(id)!!
    }

    fun findByUser(userId: Long): List<ProjectResponse> = transaction {
        Projects.select { Projects.userId eq userId }
            .map { it.toProjectResponse() }
    }

    fun findById(id: Long): ProjectResponse? = transaction {
        Projects.select { Projects.id eq id }
            .map { it.toProjectResponse() }
            .singleOrNull()
    }

    fun update(projectId: Long, req: UpdateProjectRequest): ProjectResponse? {
        transaction {
            Projects.update({ Projects.id eq projectId }) { row ->
                row[title] = req.title
                row[description] = req.description
                row[updatedAt] = LocalDateTime.now()
            }
        }
        return findById(projectId)
    }

    fun delete(projectId: Long): Boolean = transaction {
        Projects.deleteWhere { Projects.id eq projectId } > 0
    }
}