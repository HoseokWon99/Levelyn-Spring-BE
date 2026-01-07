package org.levelyn.inventory.service

import org.levelyn.common.event.inventory.ItemsAddedEvent
import org.levelyn.common.outbox.OutboxService
import org.levelyn.inventory.domain.repository.ItemInventoriesRepository
import org.levelyn.inventory.dto.ItemDTO
import org.levelyn.inventory.dto.ItemFilters
import org.levelyn.inventory.dto.UserItemDTO
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class UserItemsServiceImpl(
    private val _inventoriesRepo: ItemInventoriesRepository,
    private val _itemsClient: ItemsClientService,
    private val _outboxService: OutboxService,
) : UserItemsService {
    @Transactional
    override suspend fun addItems(
        userId: Long,
        itemIds: List<Long>
    ): List<ItemDTO> {
        val newItems = _itemsClient.fetchItems(itemIds)

        _inventoriesRepo.findBy(userId, ItemFilters(itemIds))
            .apply { newItems.forEach { (id, type) -> addItem(id, type) } }
            .let { _inventoriesRepo.save(it) }

        _outboxService.enqueue(
            ItemsAddedEvent(
                userId = userId,
                addedItems = newItems.map { ItemsAddedEvent.AddedItem(it.id, it.name) },
            )
        )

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
