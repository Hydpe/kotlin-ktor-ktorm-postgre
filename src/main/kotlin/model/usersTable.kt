package com.example.model
import org.ktorm.schema.Table
import org.ktorm.schema.int
import org.ktorm.schema.varchar

object usersTable: Table<Nothing>("users") {
    val id = int("id").primaryKey()
    val name = varchar("name")
    val email = varchar("email")
}