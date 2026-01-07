package org.levelyn.avatar.service

import org.levelyn.avatar.domain.repository.ItemInventoriesRepository
import org.levelyn.avatar.dto.ItemDTO
import org.levelyn.avatar.dto.ItemFilters
import org.levelyn.avatar.dto.UserItemDTO
import org.springframework.stereotype.Service

@Service
class UserItemsServiceImpl(
    private val _inventoriesRepo: ItemInventoriesRepository,
    private val _itemsClient: ItemsClientService,
) : UserItemsService {
    override suspend fun addItems(
        userId: Long,
        itemIds: List<Long>
    ): List<ItemDTO> {
        val inventory = _inventoriesRepo.findBy(userId, ItemFilters(itemIds))

        val newItems = _itemsClient.fetchItems(itemIds)
            .apply { forEach { (id, type) -> inventory.addItem(id, type) } }

        _inventoriesRepo.save(inventory)
        return newItems
    }

    override suspend fun getAllItems(userId: Long): List<UserItemDTO> {
        val equippedMap = _inventoriesRepo.findBy(userId)
            .items.associate { it.id to it.equipped }

        return _itemsClient
            .fetchItems(equippedMap.keys.toList())
            .asSequence()
            .filter { equippedMap.containsKey(it.id) }
            .map { UserItemDTO(it, equippedMap[it.id]!!) }
            .toList()
    }

    override suspend fun updateEquipped(userId: Long, itemIds: List<Long>) {
        val inventory = _inventoriesRepo.findBy(userId, ItemFilters(itemIds, true))
        itemIds.forEach(inventory::updateSlot)
        _inventoriesRepo.save(inventory)
    }
}
