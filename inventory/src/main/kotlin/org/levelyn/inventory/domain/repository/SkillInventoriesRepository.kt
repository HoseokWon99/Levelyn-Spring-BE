package org.levelyn.inventory.domain.repository

import org.levelyn.inventory.domain.model.SkillInventory
import org.levelyn.inventory.dto.SkillFilters

interface SkillInventoriesRepository {
    suspend fun save(inventory: SkillInventory)

    suspend fun findBy(
        userId: Long,
        filters: SkillFilters = SkillFilters(),
    ): SkillInventory
}
