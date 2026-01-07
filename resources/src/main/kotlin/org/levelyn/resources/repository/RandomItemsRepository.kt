package org.levelyn.resources.repository

import org.levelyn.resources.domain.RandomItem

interface RandomItemsRepository {
    suspend fun saveAll(items: List<RandomItem>)
    suspend fun findItemIdByScoreBetween(minScore: Double, maxScore: Double): Long?
}
