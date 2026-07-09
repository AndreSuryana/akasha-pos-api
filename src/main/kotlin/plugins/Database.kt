package com.andresuryana.akashapos.plugins

import io.ktor.server.application.*
import org.jetbrains.exposed.v1.jdbc.Database

fun Application.configureDatabase() {

    val config = environment.config

    val jdbcUrl = config.property("database.jdbcUrl").getString()
    val driver = config.property("database.driver").getString()
    val user = config.property("database.user").getString()
    val password = config.property("database.password").getString()

    log.info("Connecting to database: $jdbcUrl")

    Database.connect(
        url = jdbcUrl,
        driver = driver,
        user = user,
        password = password,
    )
}