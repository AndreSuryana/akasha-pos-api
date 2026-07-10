package com.andresuryana.akashapos.modules.auth.domain.model

import kotlin.time.Clock
import kotlin.time.Instant
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
@JvmInline
value class UserId(val value: Uuid) {
    init {
        require(value != Uuid.NIL) {
            "UserId cannot be null or blank."
        }
    }

    override fun toString(): String = value.toString()

    companion object {
        fun generate() = UserId(Uuid.generateV7())
    }
}

@JvmInline
value class Username(val value: String) {
    init {
        require(value.isNotBlank()) {
            "Username cannot be empty."
        }

        require(value.length in 3..50) {
            "Username must be between 3 and 50 characters."
        }

        require(USERNAME_REGEX.matches(value)) {
            "Username contains invalid characters."
        }
    }

    override fun toString(): String = value

    companion object {
        private val USERNAME_REGEX = Regex("^[a-zA-Z0-9._-]+$")
    }
}

@JvmInline
value class Email private constructor(val value: String) {

    companion object {

        operator fun invoke(value: String): Email {
            val normalized = value.trim().lowercase()

            require(normalized.isNotBlank()) {
                "Email cannot be blank."
            }

            require(normalized.contains('@')) {
                "Invalid email address."
            }

            return Email(normalized)
        }
    }

    override fun toString(): String = value
}

enum class UserStatus {
    PENDING,
    ACTIVE,
    SUSPENDED,
}

data class User(
    val id: UserId,
    val username: Username,
    val email: Email? = null,
    val displayName: String,
    val status: UserStatus = UserStatus.PENDING,
    val createdAt: Instant,
    val updatedAt: Instant,
) {

    fun activate(): User =
        copy(
            status = UserStatus.ACTIVE,
            updatedAt = Clock.System.now(),
        )

    fun suspend(): User =
        this.copy(
            status = UserStatus.SUSPENDED,
            updatedAt = Clock.System.now(),
        )

    fun rename(displayName: String): User {
        require(displayName.isNotBlank()) {
            "Display name cannot be blank."
        }

        return copy(
            displayName = displayName,
            updatedAt = Clock.System.now(),
        )
    }
}
