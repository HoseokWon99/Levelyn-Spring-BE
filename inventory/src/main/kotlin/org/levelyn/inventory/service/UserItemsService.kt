package org.levelyn.inventory.service

import org.levelyn.inventory.dto.ItemDTO
import org.levelyn.inventory.dto.UserItemDTO

interface UserItemsService {
    suspend fun addItems(userId: Long, itemIds: List<Long>): List<ItemDTO>
    suspend fun getAllItems(userId: Long): List<UserItemDTO>
    suspend fun updateEquipped(userId: Long, itemIds: List<Long>)
}
