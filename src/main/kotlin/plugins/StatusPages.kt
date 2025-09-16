// kotlin
package com.meesam.plugins

import com.meesam.services.NotFoundException
import com.meesam.services.ValidationException
import io.ktor.http.*
import io.ktor.server.application.*
//import io.ktor.server.plugins.statuspages.*
import io.ktor.server.response.*

/*
fun Application.configureStatusPages() {
    install(StatusPages) {
        exception<ValidationException> { call, cause ->
            call.respond(HttpStatusCode.BadRequest, mapOf("error" to cause.message))
        }
        exception<NotFoundException> { call, cause ->
            call.respond(HttpStatusCode.NotFound, mapOf("error" to cause.message))
        }
        exception<Throwable> { call, cause ->
            // Avoid leaking internals; log cause
            environment.log.error("Unhandled error", cause)
            call.respond(HttpStatusCode.InternalServerError, mapOf("error" to "Internal server error"))
        }
    }
}*/