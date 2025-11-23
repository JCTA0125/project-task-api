package com.example.project_task_api.controller

import com.example.project_task_api.dto.CreateTagRequest
import com.example.project_task_api.dto.TagResponse
import com.example.project_task_api.service.TagService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/tags")
class TagController(
    private val tagService: TagService
) {

    @PostMapping
    fun createTag(@RequestBody req: CreateTagRequest): TagResponse {
        return tagService.create(req)
    }

    @GetMapping
    fun getTags(): List<TagResponse> {
        return tagService.getTags()
    }
}