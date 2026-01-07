package org.levelyn.inventory.service

import org.levelyn.inventory.dto.ItemDTO

interface ItemsClientService {
    suspend fun fetchItems(
        itemIds: List<Long>,
        fetchEffect: Boolean = false
    ): List<ItemDTO>
}
