package com.andresuryana.akashapos.plugins

import io.ktor.server.application.*
import org.koin.ktor.plugin.Koin

fun Application.configureDependencyInjection() {
    install(Koin) {
        modules(
            // TODO: DI Modules will be registered here
            emptyList()
        )
    }
}