package com.andresuryana.akashapos.plugins

import io.ktor.server.application.*
import io.ktor.server.plugins.requestvalidation.RequestValidation

fun Application.configureValidation() {
    install(RequestValidation) {
        // TODO: Validators will be registered here
    }
}