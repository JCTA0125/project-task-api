package com.example.project_task_api.repository

import com.example.project_task_api.db.Tags
import com.example.project_task_api.db.TaskStatus
import com.example.project_task_api.db.TaskTags
import com.example.project_task_api.db.Tasks
import com.example.project_task_api.db.toTaskResponse
import com.example.project_task_api.dto.CreateTaskRequest
import com.example.project_task_api.dto.TagResponse
import com.example.project_task_api.dto.TaskResponse
import com.example.project_task_api.dto.UpdateTaskRequest
import org.jetbrains.exposed.sql.SortOrder
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.andWhere
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.insertAndGetId
import org.jetbrains.exposed.sql.select
import org.jetbrains.exposed.sql.transactions.transaction
import org.jetbrains.exposed.sql.update
import org.springframework.stereotype.Repository
import java.time.LocalDateTime

@Repository
class TaskRepository {

    fun create(projectId: Long, req: CreateTaskRequest): TaskResponse {
        val taskId = transaction {
            Tasks.insertAndGetId { row ->
                row[Tasks.projectId] = projectId
                row[title] = req.title
                row[description] = req.description
                row[status] = req.status ?: TaskStatus.TODO
                row[priority] = req.priority ?: 0
                row[dueDate] = req.dueDate
            }.value
        }

        updateTaskTags(taskId, req.tagIds ?: emptyList())

        return findById(taskId)!!
    }

    fun findById(taskId: Long): TaskResponse? = transaction {
        val row = Tasks.select { Tasks.id eq taskId }.singleOrNull() ?: return@transaction null
        val tags = findTaskTags(taskId)   // TagResponse 리스트
        row.toTaskResponse(tags)

    }

    fun findByProject(
        projectId: Long,
        status: TaskStatus?,
        tagIds: List<Long>?,
        sortFields: List<String>,
        order: String,
        page: Int,
        size: Int
    ): List<TaskResponse> = transaction {

        var query = Tasks.select { Tasks.projectId eq projectId }

        // 상태 필터
        if (status != null) query = query.andWhere { Tasks.status eq status }

        // 태그 필터
        if (!tagIds.isNullOrEmpty()) {
            query = query.andWhere {
                Tasks.id inSubQuery (
                        TaskTags.slice(TaskTags.taskId)
                            .select { TaskTags.tagId inList tagIds }
                        )
            }
        }

        // 정렬 조건
        // 정렬 조건
        val orderBy = sortFields.map { field ->
            val column = when (field) {
                "dueDate" -> Tasks.dueDate
                "priority" -> Tasks.priority
                "createdAt" -> Tasks.createdAt
                else -> Tasks.id
            }

            val sortOrder = if (order == "asc") SortOrder.ASC else SortOrder.DESC

            column to sortOrder
        }

        query.orderBy(*orderBy.toTypedArray())
            .limit(size, offset = (page * size).toLong())
            .map { row ->
                val tags = findTaskTags(row[Tasks.id].value)
                row.toTaskResponse(tags)
            }
    }

    fun update(taskId: Long, req: UpdateTaskRequest): TaskResponse? {
        transaction {
            Tasks.update({ Tasks.id eq taskId }) { row ->
                req.title?.let { row[title] = it }
                req.description?.let { row[description] = it }
                req.status?.let { row[status] = it }
                req.priority?.let { row[priority] = it }
                row[dueDate] = req.dueDate
                row[updatedAt] = LocalDateTime.now()
            }

            if (req.tagIds != null) {
                updateTaskTags(taskId, req.tagIds)
            }
        }

        return findById(taskId)
    }

    fun delete(taskId: Long): Boolean = transaction {
        TaskTags.deleteWhere { TaskTags.taskId eq taskId }
        Tasks.deleteWhere { Tasks.id eq taskId } > 0
    }

    /** 태그 연결 테이블 업데이트 */
    private fun updateTaskTags(taskId: Long, tagIds: List<Long>) = transaction {
        TaskTags.deleteWhere { TaskTags.taskId eq taskId }

        tagIds.forEach { tagId ->
            TaskTags.insert {
                it[TaskTags.taskId] = taskId
                it[TaskTags.tagId] = tagId
            }
        }
    }

    /** 태그 ID 리스트 조회 */
    private fun findTaskTagIds(taskId: Long): List<Long> = transaction {
        TaskTags
            .select { TaskTags.taskId eq taskId }
            .map { it[TaskTags.tagId] }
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