package com.andresuryana.akashapos.modules.auth.domain.model

import kotlin.time.Clock
import kotlin.time.Instant

@JvmInline
value class HashedPassword(val value: String) {
    init {
        require(value.isNotBlank()) {
            "Password hash cannot be blank."
        }
    }

    override fun toString(): String = value
}

data class Credential(
    val userId: UserId,
    val passwordHash: HashedPassword,
    val passwordChangedAt: Instant,
    val failedLoginAttempts: Int = 0,
    val lockedUntil: Instant? = null,
) {

    fun changePassword(passwordHash: HashedPassword): Credential =
        copy(
            passwordHash = passwordHash,
            passwordChangedAt = Clock.System.now(),
            failedLoginAttempts = 0,
            lockedUntil = null,
        )

    fun recordFailedLogin(): Credential =
        copy(
            failedLoginAttempts = failedLoginAttempts + 1,
        )

    fun resetFailedLoginAttempts(): Credential =
        copy(
            failedLoginAttempts = 0,
        )
}
