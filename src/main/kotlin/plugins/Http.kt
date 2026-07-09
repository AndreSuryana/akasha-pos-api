package com.andresuryana.akashapos.plugins

import io.ktor.server.application.*
import io.ktor.http.*
import io.ktor.server.plugins.callid.CallId
import io.ktor.server.plugins.calllogging.CallLogging
import io.ktor.server.plugins.cors.routing.*
import io.ktor.server.plugins.compression.*
import io.ktor.server.plugins.defaultheaders.*
import io.ktor.server.plugins.statuspages.StatusPages
import io.ktor.server.response.respond
import java.util.UUID

fun Application.configureHttp() {

    val logger = environment.log

    install(DefaultHeaders)

    install(CallLogging)

    install(CallId) {
        generate { UUID.randomUUID().toString() }
        verify { it.isNotBlank() }
    }

    install(Compression) {
        gzip()
    }

    install(CORS) {
        anyHost() // TODO: Don't do this in production if possible. Try to limit it.
        allowHeader(HttpHeaders.Authorization)
        allowHeader(HttpHeaders.ContentType)
        allowMethod(HttpMethod.Get)
        allowMethod(HttpMethod.Post)
        allowMethod(HttpMethod.Put)
        allowMethod(HttpMethod.Delete)
    }

    install(StatusPages) {
        exception<Throwable> { call, cause ->
            logger.error("Unhandled exception", cause)

            call.respond(
                HttpStatusCode.InternalServerError,
                mapOf(
                    "message" to "Internal server error"
                )
            )
        }
    }
}
