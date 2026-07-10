package com.andresuryana.akashapos.modules.auth.domain.repository

import com.andresuryana.akashapos.modules.auth.domain.model.*

interface SessionRepository {

    suspend fun findById(id: SessionId): Session?

    suspend fun findByUserId(userId: UserId): List<Session>

    suspend fun save(session: Session): Session

    suspend fun update(session: Session): Session

    suspend fun revokeByUserId(userId: UserId)
}