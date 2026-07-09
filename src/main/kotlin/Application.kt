package com.andresuryana.akashapos

import com.andresuryana.akashapos.plugins.*
import io.ktor.server.application.*

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    configureSerialization()
    configureHttp()
    configureSecurity()
    configureDatabase()
    configureDependencyInjection()
    configureValidation()
    configureRouting()
}