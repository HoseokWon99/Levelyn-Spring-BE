package org.levelyn.avatar.domain.repository

import org.levelyn.avatar.domain.model.Stat

interface StatsRepository {
    suspend fun save(stat: Stat)
    suspend fun insert(userId: Long): Boolean
    suspend fun findByUserId(userId: Long): Stat?
}
