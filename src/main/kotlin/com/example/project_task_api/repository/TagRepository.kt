package com.example.project_task_api.repository

import com.example.project_task_api.db.Tags
import com.example.project_task_api.db.TaskTags
import com.example.project_task_api.db.toTagResponse
import com.example.project_task_api.dto.CreateTagRequest
import com.example.project_task_api.dto.TagResponse
import org.jetbrains.exposed.sql.SortOrder
import org.jetbrains.exposed.sql.andWhere
import org.jetbrains.exposed.sql.insertAndGetId
import org.jetbrains.exposed.sql.select
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.transaction
import org.springframework.stereotype.Repository

@Repository
class TagRepository {

    fun create(req: CreateTagRequest): TagResponse {
        val id = transaction {
            Tags.insertAndGetId { row ->
                row[Tags.name] = req.name
            }.value
        }
        return findById(id)!!
    }

    fun findById(id: Long): TagResponse? {
        return transaction {
            Tags.select { Tags.id eq id }
                .singleOrNull()
                ?.toTagResponse()
        }
    }

    fun search(search: String?, page: Int, size: Int): List<TagResponse> {
        return transaction {
            val query = Tags.selectAll()

            if (!search.isNullOrBlank()) {
                query.andWhere { Tags.name like "%$search%" }
            }

            query
                .limit(size, offset = (page * size).toLong())
                .orderBy(Tags.createdAt to SortOrder.DESC)
                .map { it.toTagResponse() }
        }
    }

    fun findAll(): List<TagResponse> = transaction {
        Tags.selectAll()
            .map { row ->
                TagResponse(
                    id = row[Tags.id].value,
                    name = row[Tags.name],
                    createdAt = row[Tags.createdAt]
                )
            }
    }

    private fun findTaskTags(taskId: Long): List<TagResponse> = transaction {
        (TaskTags innerJoin Tags)
            .select { TaskTags.taskId eq taskId }
            .map {
                TagResponse(
                    id = it[Tags.id].value,
                    name = it[Tags.name],
                    createdAt = it[Tags.createdAt]
                )
            }
    }
}