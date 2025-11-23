package com.example.project_task_api.service

import com.example.project_task_api.dto.CreateTagRequest
import com.example.project_task_api.dto.TagResponse
import com.example.project_task_api.repository.TagRepository
import org.springframework.stereotype.Service

@Service
class TagService(
    private val tagRepository: TagRepository
) {
    fun create(req: CreateTagRequest): TagResponse {
        return tagRepository.create(req)
    }

    fun list(search: String?, page: Int, size: Int): List<TagResponse> {
        return tagRepository.search(search, page, size)
    }

    fun getTags(): List<TagResponse> {
        return tagRepository.findAll()
    }
}