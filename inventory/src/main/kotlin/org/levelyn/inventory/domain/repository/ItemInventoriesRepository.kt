package org.levelyn.inventory.domain.repository

import org.levelyn.inventory.domain.model.ItemInventory
import org.levelyn.inventory.dto.ItemFilters

interface ItemInventoriesRepository {
    suspend fun save(inventory: ItemInventory)
    suspend fun findBy(userId: Long, filters: ItemFilters = ItemFilters()): ItemInventory
}
