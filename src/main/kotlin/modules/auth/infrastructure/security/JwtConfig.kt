package com.andresuryana.akashapos.modules.auth.infrastructure.security

import com.andresuryana.akashapos.common.serialization.KotlinDurationSerializer
import kotlinx.serialization.Serializable
import kotlin.time.Duration

@Serializable
data class JwtConfig(
    val issuer: String,
    val audience: String,
    val realm: String,
    val secret: String,

    @Serializable(with = KotlinDurationSerializer::class)
    val expiresIn: Duration,
)
