package com.example.project_task_api.controller

import com.example.project_task_api.dto.CreateProjectRequest
import com.example.project_task_api.dto.CustomUserPrincipal
import com.example.project_task_api.dto.ProjectResponse
import com.example.project_task_api.dto.UpdateProjectRequest
import com.example.project_task_api.service.ProjectService
import org.springframework.http.HttpStatus
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/projects")
class ProjectController(
    private val projectService: ProjectService,
) {

    @PostMapping
    fun createProject(
        @AuthenticationPrincipal user: CustomUserPrincipal,
        @RequestBody req: CreateProjectRequest
    ): ProjectResponse {
        return projectService.createProject(user.id, req)
    }

    @GetMapping
    fun getProjects(
        @AuthenticationPrincipal user: CustomUserPrincipal
    ): List<ProjectResponse> {
        return projectService.getProjects(user.id)
    }

    @GetMapping("/{projectId}")
    fun getProject(
        @AuthenticationPrincipal user: CustomUserPrincipal,
        @PathVariable projectId: Long
    ): ProjectResponse {
        return projectService.getProject(user.id, projectId)
    }

    @PutMapping("/{projectId}")
    fun updateProject(
        @AuthenticationPrincipal user: CustomUserPrincipal,
        @PathVariable projectId: Long,
        @RequestBody req: UpdateProjectRequest
    ): ProjectResponse {
        return projectService.updateProject(user.id, projectId, req)
    }

    @DeleteMapping("/{projectId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteProject(
        @AuthenticationPrincipal user: CustomUserPrincipal,
        @PathVariable projectId: Long
    ) {
        projectService.deleteProject(user.id, projectId)
    }
}