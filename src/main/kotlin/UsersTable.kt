package com.example


import org.ktorm.schema.Table
import org.ktorm.schema.int
import org.ktorm.schema.varchar

object UsersTable : Table<Nothing>("Users") {
    val id =int("id").primaryKey()
    val name=varchar("name")
    val email= varchar("email")
}