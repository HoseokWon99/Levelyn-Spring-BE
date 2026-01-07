package org.levelyn.resources.repository

import org.levelyn.resources.domain.Monster
import org.springframework.data.repository.kotlin.CoroutineCrudRepository

interface MonstersRepository : CoroutineCrudRepository<Monster, Long> {
    suspend fun findAllByRegionId(regionId: Long): List<Monster>
}
