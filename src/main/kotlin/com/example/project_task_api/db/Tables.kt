package com.example.project_task_api.db

import com.example.project_task_api.db.Projects.defaultExpression
import org.jetbrains.exposed.dao.id.LongIdTable
import org.jetbrains.exposed.sql.javatime.datetime
import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.javatime.CurrentDateTime

object Users : BaseTable("users") {
    val email = varchar("email", 255).uniqueIndex()
    val passwordHash = varchar("password_hash", 255)
    val name = varchar("name", 15)
}

object Projects : BaseTable("projects") {
    val userId = long("user_id").references(Users.id)
    val title = varchar("title", 255)
    val description = text("description").nullable()
}

object Tasks : BaseTable("tasks") {
    val projectId = long("project_id").references(Projects.id)
    val title = varchar("title", 255)
    val description = text("description").nullable()
    val status = enumerationByName("status", 10, TaskStatus::class)
    val priority = short("priority") // TINYINT
    val dueDate = datetime("due_date").nullable()
}

enum class TaskStatus {
    TODO, DOING, DONE
}

object Tags : LongIdTable("tags") {
    val name = varchar("name", 255).uniqueIndex()
    val createdAt = datetime("created_at").defaultExpression(CurrentDateTime)
}

object TaskTags : Table("task_tags") {
    val taskId = long("task_id").references(Tasks.id)
    val tagId = long("tag_id").references(Tags.id)
    val createdAt = datetime("created_at").defaultExpression(CurrentDateTime)

    override val primaryKey = PrimaryKey(taskId, tagId)
}