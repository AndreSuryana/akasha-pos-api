package com.andresuryana.akashapos.modules.auth.infrastructure.security

import com.andresuryana.akashapos.modules.auth.domain.model.SessionId
import com.andresuryana.akashapos.modules.auth.domain.model.UserId
import com.auth0.jwt.JWT
import com.auth0.jwt.JWTVerifier
import com.auth0.jwt.algorithms.Algorithm
import com.auth0.jwt.interfaces.DecodedJWT
import io.ktor.server.auth.jwt.JWTCredential
import io.ktor.server.auth.jwt.JWTPrincipal
import kotlin.time.Clock
import kotlin.time.toJavaInstant

class JwtService(
    private val config: JwtConfig,
) {

    private val algorithm = Algorithm.HMAC256(config.secret)

    val verifier: JWTVerifier = JWT
        .require(algorithm)
        .withIssuer(config.issuer)
        .withAudience(config.audience)
        .build()

    val realm: String
        get() = config.realm

    fun generateAccessToken(
        userId: UserId,
        sessionId: SessionId,
    ): String {

        val now = Clock.System.now()
        val expiresAt = now + config.expiresIn

        return JWT
            .create()
            .withIssuer(config.issuer)
            .withAudience(config.audience)
            .withSubject(userId.toString())
            .withClaim("sid", sessionId.toString())
            .withIssuedAt(now.toJavaInstant())
            .withExpiresAt(expiresAt.toJavaInstant())
            .sign(algorithm)
    }

    fun verify(token: String): DecodedJWT =
        verifier.verify(token)

    fun validate(
        credential: JWTCredential,
    ): JWTPrincipal? {

        val payload = credential.payload

        val subject = payload.subject
        val sessionId = payload.getClaim("sid").asString()

        if (subject.isNullOrBlank()) {
            return null
        }

        if (sessionId.isNullOrBlank()) {
            return null
        }

        return JWTPrincipal(payload)
    }
}