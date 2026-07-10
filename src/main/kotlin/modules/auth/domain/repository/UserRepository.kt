package com.andresuryana.akashapos.modules.auth.domain.repository

import com.andresuryana.akashapos.modules.auth.domain.model.*

interface UserRepository {

    suspend fun findById(id: UserId): User?

    suspend fun findByIds(ids: Collection<UserId>): List<User>

    suspend fun findByUsername(username: Username): User?

    suspend fun findByEmail(email: Email): User?

    suspend fun existsByUsername(username: Username): Boolean

    suspend fun existsByEmail(email: Email): Boolean

    suspend fun save(user: User): User

    suspend fun update(user: User): User
}