package org.levelyn.avatar.domain.repository

import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.reactive.asFlow
import kotlinx.coroutines.reactive.awaitSingle
import kotlinx.coroutines.reactive.collect
import org.levelyn.avatar.domain.model.ItemInventory
import org.levelyn.avatar.dto.ItemFilters
import org.levelyn.avatar.infra.entity.UserItemEntity
import org.levelyn.avatar.infra.entity.UserItemEntityId
import org.levelyn.avatar.infra.repository.UserItemsR2dbcRepository
import org.levelyn.avatar.domain.vo.ItemView
import org.springframework.stereotype.Repository
import reactor.core.publisher.Flux

@Repository
class ItemInventoriesRepositoryImpl(
    private val _userItemsRepo: UserItemsR2dbcRepository,
) : ItemInventoriesRepository {
    override suspend fun save(inventory: ItemInventory) {
        Flux.fromIterable(inventory.items)
            .filter { it.isNewOrUpdated }
            .map { UserItemEntity(inventory.userId, it.id, it.type, it.equipped) }
            .let(_userItemsRepo::saveAll)
    }

    override suspend fun findBy(userId: Long, filters: ItemFilters): ItemInventory {
        val (itemIds, orEquipped) = filters

        val entities = if (itemIds.isEmpty()) {
            if (orEquipped == null) _userItemsRepo.findAllByIdUserId(userId)
            else _userItemsRepo.findAllByIdUserIdAndEquipped(userId, orEquipped)
        }
        else {
            val ids = itemIds.map { UserItemEntityId(userId, it) }
            if (orEquipped == null) _userItemsRepo.findAllById(ids)
            else _userItemsRepo.findAllByIdInAndEquipped(ids, orEquipped)
        }

        return entities
            .map { Triple(it.itemId!!, it.itemType, it.equipped) }
            .collectList()
            .map { ItemInventory(userId, it) }
            .awaitSingle()
    }
}
