package com.example.repo

import com.example.model.User
import com.example.model.usersTable
import org.ktorm.database.Database
import org.ktorm.dsl.eq
import org.ktorm.dsl.from
import org.ktorm.dsl.insert
import org.ktorm.dsl.select
import org.ktorm.dsl.where
import org.ktorm.dsl.delete
import org.ktorm.dsl.update

class UserRepo(val database: Database) {
    fun getAllUsers(): List<User> {
        val userList = mutableListOf<User>()
        val query = database.from(usersTable).select()
        for (row in query) {
            val user = User(
                id = row[usersTable.id]!!,
                name = row[usersTable.name]!!,
                email = row[usersTable.email]!!
            )
            userList.add(user)
        }
        return userList
    }
    fun getUserById(id: Int): User? {
        val query = database.from(usersTable).select().where { usersTable.id eq id }
        for (row in query) {
            return User(
                id = row[usersTable.id]!!,
                name = row[usersTable.name]!!,
                email = row[usersTable.email]!!
            )
        }
        return  null
    }
    fun insertUser(user: User) {
        database.insert(usersTable, { table ->
            set(column = table.name, value = user.name)
            set(column = table.email, value = user.email)
        })
    }
    /*
    fun updateUser(user: User) {
        database.update(usersTable, { table ->
            set(column = table.name, value = user.name)
            set(column = table.email, value = user.email)
            where { table.id eq user.id }
        })
    }*/
    fun updateUser(user: User) {
        if (user.id == null) return
        database.update(usersTable) { table ->
            set(table.name, user.name)
            set(table.email, user.email)
            where {
                table.id eq user.id
            }
        }
    }
    fun updateUserByName(id: Int, user: User) {
        if (user.name == null) return
        database.update(usersTable) { table ->
            set(table.name, user.name)
            set(table.email, user.email)
            where{
                table.name eq user.name
            }
        }
    }
    fun updateUserByEmail(id: Int, user: User) {
        if (user.email == null) return
        database.update(usersTable) { table ->
            set(table.name, user.name)
            set(table.email, user.email)
            where {
                table.email eq user.email
            }
        }
    }
    fun deleteUserById(id: Int?) {
        if (id == null) return
        database.delete(usersTable) { table ->
            table.id eq id
        }
    }
    fun deleteUserByName(name: String) {
        if(name=="") return
        database.delete(usersTable){ table ->
            table.name eq name
        }
    }
    fun deleteUserByEmail(email: String) {
        if(email=="") return
        database.delete(usersTable){
             table -> table.email eq email
        }
    }
}
/*
Function call: getAllUsers()
          |
          v
+----------------------------+
| Create empty list: userList|
+----------------------------+
          |
          v
+-------------------------------------------+
| Query database: SELECT * FROM users       |
| Returns Query object with rows:           |
|                                           |
| Row 1: {id=1, name="Ali", email="a@x.com"}|
| Row 2: {id=2, name="Bob", email="b@x.com"}|
| ...                                       |
+-------------------------------------------+
          |
          v
[Start for-loop] --> Iterates each row in Query
          |
          v
For Row 1:
    row[usersTable.id] = 1
    row[usersTable.name] = "Ali"
    row[usersTable.email] = "a@x.com"
    User object created: User(1, "Ali", "a@x.com")
    Added to userList
          |
          v
For Row 2:
    row[usersTable.id] = 2
    row[usersTable.name] = "Bob"
    row[usersTable.email] = "b@x.com"
    User object created: User(2, "Bob", "b@x.com")
    Added to userList
          |
          v
[All rows processed?] --> Yes
          |
          v
Return userList
          |
          v
Output: List<User> = [User(1, "Ali", "a@x.com"), User(2, "Bob", "b@x.com"), ...]
 */
