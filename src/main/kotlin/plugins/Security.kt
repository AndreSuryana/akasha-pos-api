package com.andresuryana.akashapos.plugins

import com.andresuryana.akashapos.modules.auth.infrastructure.security.JwtConfig
import com.andresuryana.akashapos.modules.auth.infrastructure.security.JwtService
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*
import io.ktor.server.config.*

fun Application.configureSecurity() {

    val config = environment.config
        .config("jwt")
        .getAs<JwtConfig>()

    val jwtService = JwtService(config)

    authentication {

        jwt("auth-jwt") {

            realm = jwtService.realm

            verifier(jwtService.verifier)

            validate { credential ->
                jwtService.validate(credential)
            }
        }
    }
}