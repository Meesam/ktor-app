// kotlin
package com.meesam.plugins

import com.meesam.routes.authorRoutes
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        get("/health") { call.respond(mapOf("status" to "ok")) }

        route("/api"){
            authorRoutes()
        }

    }
}