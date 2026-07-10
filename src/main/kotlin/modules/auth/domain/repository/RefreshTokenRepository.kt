package com.andresuryana.akashapos.modules.auth.domain.repository

import com.andresuryana.akashapos.modules.auth.domain.model.*

interface RefreshTokenRepository {

    suspend fun findById(id: RefreshTokenId): RefreshToken?

    suspend fun findByToken(token: RefreshTokenValue): RefreshToken?

    suspend fun findByUserId(userId: UserId): RefreshToken?

    suspend fun save(token: RefreshTokenValue): RefreshToken

    suspend fun update(token: RefreshTokenValue): RefreshToken

    suspend fun revokeByUserId(userId: UserId)
}