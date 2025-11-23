package com.example.project_task_api

import com.example.project_task_api.db.Projects
import com.example.project_task_api.db.Tags
import com.example.project_task_api.db.TaskTags
import com.example.project_task_api.db.Tasks
import com.example.project_task_api.db.Users
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.transaction
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class ProjectTaskApiApplication

fun main(args: Array<String>) {
//    Database.connect(
//        url = "jdbc:mysql://localhost:3306/apiDB",
//        driver = "com.mysql.cj.jdbc.Driver",
//        user = "root",
//        password = "1228"
//    )
//
//    transaction {
//        SchemaUtils.create(Users, Projects, Tasks, Tags, TaskTags)
//    }

	runApplication<ProjectTaskApiApplication>(*args)
}