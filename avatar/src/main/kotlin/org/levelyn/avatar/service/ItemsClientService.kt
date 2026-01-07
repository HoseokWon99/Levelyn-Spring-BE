package org.levelyn.avatar.service

import org.levelyn.avatar.dto.ItemDTO

interface ItemsClientService {
    suspend fun fetchItems(
        itemIds: List<Long>,
        fetchEffect: Boolean = false
    ): List<ItemDTO>
}
