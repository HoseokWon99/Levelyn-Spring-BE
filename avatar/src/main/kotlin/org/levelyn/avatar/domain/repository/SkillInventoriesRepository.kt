package org.levelyn.avatar.domain.repository

import org.levelyn.avatar.domain.model.SkillInventory
import org.levelyn.avatar.dto.SkillFilters

interface SkillInventoriesRepository {
    suspend fun save(inventory: SkillInventory)

    suspend fun findBy(
        userId: Long,
        filters: SkillFilters = SkillFilters(),
    ): SkillInventory
}
