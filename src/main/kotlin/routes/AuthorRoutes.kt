package com.meesam.routes

import com.meesam.domain.models.AuthorCreateDto
import com.meesam.services.AuthorService
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.request.receiveText
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.route

fun Route.authorRoutes(service: AuthorService = AuthorService()) {

    route("/author") {
        post {
            val body = call.receive<AuthorCreateDto>()
            val result = service.createAuthor(body)
            call.respond(HttpStatusCode.Created, result)
        }

        get {
            val result = service.getAllAuthor()
            call.respond(HttpStatusCode.OK, result)
        }
    }

}