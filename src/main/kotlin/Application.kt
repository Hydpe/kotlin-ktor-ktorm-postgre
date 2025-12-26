package com.example

import io.ktor.server.application.*
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}
fun Application.module() {

    configureSerialization()
    DatabaseConfig.init()
    install(ContentNegotiation) {
        json()
    }
    configureRouting()
}
