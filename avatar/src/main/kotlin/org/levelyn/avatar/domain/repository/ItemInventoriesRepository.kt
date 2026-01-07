package org.levelyn.avatar.domain.repository

import org.levelyn.avatar.domain.model.ItemInventory
import org.levelyn.avatar.dto.ItemFilters

interface ItemInventoriesRepository {
    suspend fun save(inventory: ItemInventory)
    suspend fun findBy(userId: Long, filters: ItemFilters = ItemFilters()): ItemInventory
}
