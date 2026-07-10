package com.andresuryana.akashapos.modules.auth.domain.model

import kotlin.time.Clock
import kotlin.time.Instant
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
@JvmInline
value class RefreshTokenId(val value: Uuid) {
    init {
        require(value != Uuid.NIL) {
            "UserId cannot be null or blank."
        }
    }

    override fun toString(): String = value.toString()

    companion object {
        fun generate() = RefreshTokenId(Uuid.generateV7())
    }
}

@JvmInline
value class RefreshTokenValue(val value: String) {
    init {
        require(value.isNotBlank()) {
            "Refresh token cannot be blank."
        }
    }

    override fun toString(): String = value
}

data class RefreshToken(
    val id: RefreshTokenId,
    val userId: UserId,
    val token: RefreshTokenValue,
    val expiresAt: Instant,
    val revokedAt: Instant? = null,
) {

    val isRevoked: Boolean
        get() = revokedAt != null

    fun revoke(): RefreshToken =
        copy(
            revokedAt = Clock.System.now(),
        )
}
