package org.levelyn.avatar.service

import org.levelyn.avatar.dto.ItemDTO
import org.levelyn.avatar.dto.UserItemDTO

interface UserItemsService {
    suspend fun addItems(userId: Long, itemIds: List<Long>): List<ItemDTO>
    suspend fun getAllItems(userId: Long): List<UserItemDTO>
    suspend fun updateEquipped(userId: Long, itemIds: List<Long>)
}
