package com.andresuryana.akashapos.modules.auth.domain.repository

import com.andresuryana.akashapos.modules.auth.domain.model.*

interface CredentialRepository {

    suspend fun findByUserId(userId: UserId): Credential?

    suspend fun existsByUserId(userId: UserId): Boolean

    suspend fun save(credential: Credential): Credential

    suspend fun update(credential: Credential): Credential
}
