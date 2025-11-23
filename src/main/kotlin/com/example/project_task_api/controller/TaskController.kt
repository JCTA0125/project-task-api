package com.example.project_task_api.controller

import com.example.project_task_api.db.TaskStatus
import com.example.project_task_api.dto.CreateTaskRequest
import com.example.project_task_api.dto.TaskResponse
import com.example.project_task_api.dto.UpdateTaskRequest
import com.example.project_task_api.repository.TaskRepository
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/projects/{projectId}/tasks")
class TaskController(
    private val taskRepository: TaskRepository
) {

    @PostMapping
    fun create(
        @PathVariable projectId: Long,
        @RequestBody req: CreateTaskRequest
    ) = taskRepository.create(projectId, req)

    @GetMapping
    fun list(
        @PathVariable projectId: Long,
        @RequestParam(required = false) status: TaskStatus?,
        @RequestParam(required = false, name = "tag") tagIds: String?,
        @RequestParam(defaultValue = "createdAt") sort: String,
        @RequestParam(defaultValue = "desc") order: String,
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "20") size: Int
    ): List<TaskResponse> {
        val parsedTags = tagIds?.split(",")?.map { it.toLong() }
        val sortFields = sort.split(",")

        return taskRepository.findByProject(
            projectId,
            status,
            parsedTags,
            sortFields,
            order,
            page,
            size
        )
    }

    @GetMapping("/{taskId}")
    fun detail(
        @PathVariable taskId: Long
    ) = taskRepository.findById(taskId)

    @PutMapping("/{taskId}")
    fun update(
        @PathVariable taskId: Long,
        @RequestBody req: UpdateTaskRequest
    ) = taskRepository.update(taskId, req)

    @DeleteMapping("/{taskId}")
    fun delete(
        @PathVariable taskId: Long
    ) = taskRepository.delete(taskId)
}