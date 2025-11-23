package com.example.project_task_api.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Profile
import javax.sql.DataSource
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.transaction
import com.example.project_task_api.db.Projects
import com.example.project_task_api.db.Tags
import com.example.project_task_api.db.TaskTags
import com.example.project_task_api.db.Tasks
import com.example.project_task_api.db.Users

@Configuration
class ExposedConfig {

    @Bean
    @Profile("prod")
    fun connectExposedProd(dataSource: DataSource): Database {
        val db = Database.connect(dataSource)
        transaction(db) {
            SchemaUtils.create(Users, Projects, Tasks, Tags, TaskTags)
        }
        return db
    }

    @Bean
    @Profile("dev")
    fun connectExposedDev(dataSource: DataSource): Database {
        val db = Database.connect(dataSource)
        transaction(db) {
            SchemaUtils.create(Users, Projects, Tasks, Tags, TaskTags)
        }
        return db
    }
}