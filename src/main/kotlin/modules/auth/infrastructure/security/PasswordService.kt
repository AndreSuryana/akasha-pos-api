package com.andresuryana.akashapos.modules.auth.infrastructure.security

import com.andresuryana.akashapos.modules.auth.domain.model.HashedPassword
import de.mkammerer.argon2.Argon2Factory

class PasswordService {

    private val argon = Argon2Factory.create(
        Argon2Factory.Argon2Types.ARGON2id
    )

    fun hash(password: CharArray): HashedPassword {
        val hash = argon.hash(
            ITERATION,
            MEMORY,
            PARALLELISM,
            password
        )

        password.fill('\u0000')

        return HashedPassword(hash)
    }

    fun verify(
        password: CharArray,
        hashedPassword: HashedPassword,
    ): Boolean {
        return try {
            argon.verify(
                hashedPassword.value,
                password,
            )
        } finally {
            password.fill('\u0000')
        }
    }

    companion object {

        /**
         * Number of iterations.
         */
        private const val ITERATION = 3

        /**
         * Memory usage to x kibibytes.
         */
        private const val MEMORY = 64 * 1024

        /**
         * Number of threads and compute lanes.
         */
        private const val PARALLELISM = 1
    }
}