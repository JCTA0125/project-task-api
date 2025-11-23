package com.example.project_task_api.service

import com.example.project_task_api.dto.CreateProjectRequest
import com.example.project_task_api.dto.ProjectResponse
import com.example.project_task_api.dto.UpdateProjectRequest
import com.example.project_task_api.exception.ForbiddenException
import com.example.project_task_api.exception.NotFoundException
import com.example.project_task_api.repository.ProjectRepository
import org.springframework.stereotype.Service

@Service
class ProjectService(
    private val projectRepository: ProjectRepository
) {

    fun createProject(userId: Long, req: CreateProjectRequest): ProjectResponse {
        return projectRepository.create(userId, req)
    }

    fun getProjects(userId: Long): List<ProjectResponse> {
        return projectRepository.findByUser(userId)
    }

    fun getProject(userId: Long, projectId: Long): ProjectResponse {
        val project = projectRepository.findById(projectId)
            ?: throw NotFoundException("PROJECT_NOT_FOUND")

        if (project.userId != userId)
            throw ForbiddenException("FORBIDDEN")

        return project
    }

    fun updateProject(userId: Long, projectId: Long, req: UpdateProjectRequest): ProjectResponse {
        val current = projectRepository.findById(projectId)
            ?: throw NotFoundException("PROJECT_NOT_FOUND")

        if (current.userId != userId)
            throw ForbiddenException("FORBIDDEN")

        return projectRepository.update(projectId, req)
            ?: throw IllegalStateException("UPDATE_FAILED")
    }

    fun deleteProject(userId: Long, projectId: Long) {
        val current = projectRepository.findById(projectId)
            ?: throw NotFoundException("PROJECT_NOT_FOUND")

        if (current.userId != userId)
            throw ForbiddenException("FORBIDDEN")

        if (!projectRepository.delete(projectId))
            throw IllegalStateException("DELETE_FAILED")
    }
}