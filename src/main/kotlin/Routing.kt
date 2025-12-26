package com.example


import com.example.model.User
import com.example.repo.UserRepo

import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import com.example.service.service
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation

fun Application.configureRouting() {
     val repo= UserRepo(DatabaseConfig.dataBase)
     val serv: service= service(repo)
    routing {
        route("/users") {
            get("/all") {
                val list = serv.getAll()
                call.respond(list)
            }
            get("/{name}")
            {
                val name = call.parameters["id"]
                call.respondText("Hello $name!")
            }
            post("/Add") {
               // println(call.receive<User>())
                println("triggered post")
               // println(call.receive<User>())
                val user = call.receive<User>()
                serv.insert(user)
                call.respondText("success!")
            }
            put {
                val user = call.receive<User>()
                serv.update(user)
                call.respondText("success!")
            }
            delete("/{id}") {
                val id = call.parameters["id"]
                val i = id?.toIntOrNull()
                if (id == null) {
                    call.respondText("Invalid id", status = HttpStatusCode.BadRequest)
                    return@delete
                }
                serv.delete(i)
            }
            put("/id") {
                val user = call.receive<User>()
                serv.updatebyname(user);
                call.respondText("success!", status = HttpStatusCode.OK)
            }
            put("/email") {
                val user = call.receive<User>()
                serv.updatebyemail(user);
                call.respondText("success!", status = HttpStatusCode.OK)
            }
            delete(path = "/{name}") {
                val user = call.parameters["name"].toString()
                if (user == null) {
                    call.respondText("Invalid id", status = HttpStatusCode.BadRequest)
                }
                serv.deleteuserbyname(user);
            }
            delete("/{email}") {
                val email = call.parameters["email"].toString()
                if (email == null) {
                    call.respondText("Invalid id", status = HttpStatusCode.BadRequest)
                }
                serv.deleteuserbyemail(email)
            }

        }
    }
}
