package com.example
import org.ktorm.database.Database
object DatabaseConfig {
    lateinit var dataBase: Database
    fun init(){
        dataBase= Database.connect(
            url = "jdbc:postgresql://localhost:5433/test",
            driver = "org.postgresql.Driver",
            user = "postgres",
            password = "Hyder@014"
        )
    }
}