package com.example.project_task_api.user

import com.example.project_task_api.db.Users
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.javatime.CurrentDateTime
import org.jetbrains.exposed.sql.select
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.transaction
import org.springframework.stereotype.Repository

@Repository
class UserRepository {

    fun findByEmail(email: String): UserResponse? = transaction {
        Users.selectAll().where { Users.email eq email }
            .limit(1)
            .map {
                UserResponse(
                    id = it[Users.id].value,
                    email = it[Users.email],
                    name = it[Users.name]
                )
            }
            .singleOrNull()
    }

    fun saveUser(email: String, hashedPassword: String, name: String): UserResponse = transaction {
        val now = CurrentDateTime
        val id = Users.insert {
            it[Users.email] = email
            it[Users.passwordHash] = hashedPassword
            it[Users.name] = name
            it[Users.createdAt] = now
            it[Users.updatedAt] = now
        } get Users.id

        UserResponse(id.value, email, name)
    }
    fun findRawUserByEmail(email: String): RawUser? = transaction {
        Users.select { Users.email eq email }
            .map {
                RawUser(
                    id = it[Users.id].value,
                    email = it[Users.email],
                    passwordHash = it[Users.passwordHash],
                    name = it[Users.name]
                )
            }
            .singleOrNull()
    }

}