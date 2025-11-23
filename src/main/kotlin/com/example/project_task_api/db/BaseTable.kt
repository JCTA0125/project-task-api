package com.example.project_task_api.db

import org.jetbrains.exposed.dao.id.LongIdTable
import org.jetbrains.exposed.sql.javatime.CurrentDateTime
import org.jetbrains.exposed.sql.javatime.datetime

abstract class BaseTable(name: String) : LongIdTable(name) {
    val createdAt = datetime("created_at")
        .defaultExpression(CurrentDateTime)

    val updatedAt = datetime("updated_at")
        .defaultExpression(CurrentDateTime)
}