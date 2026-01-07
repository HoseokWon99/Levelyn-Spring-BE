package org.levelyn.inventory.domain.repository

import kotlinx.coroutines.reactor.awaitSingle
import org.levelyn.inventory.domain.model.ItemInventory
import org.levelyn.inventory.dto.ItemFilters
import org.levelyn.inventory.infra.entity.UserItemEntity
import org.levelyn.inventory.infra.repository.UserItemsR2dbcRepository
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate
import org.springframework.data.relational.core.query.Criteria
import org.springframework.data.relational.core.query.Query
import org.springframework.stereotype.Repository
import reactor.core.publisher.Flux

@Repository
class ItemInventoriesRepositoryImpl(
    private val _userItemsRepo: UserItemsR2dbcRepository,
    private val _template: R2dbcEntityTemplate,
) : ItemInventoriesRepository {
    override suspend fun save(inventory: ItemInventory) {
        Flux.fromIterable(inventory.items)
            .filter { it.isNewOrUpdated }
            .map {
                UserItemEntity(
                    userId = inventory.userId,
                    itemId = it.id,
                    itemType = it.type,
                    equipped = it.equipped,
                    isNew = it.isNew,
                )
            }
            .let(_userItemsRepo::saveAll)
            .count()
            .awaitSingle()
    }

    override suspend fun findBy(userId: Long, filters: ItemFilters): ItemInventory {
        return _template.select(UserItemEntity::class.java)
            .matching(makeQuery(userId, filters))
            .all()
            .map { Triple(it.itemId!!, it.itemType, it.equipped) }
            .collectList()
            .map { ItemInventory(userId, it) }
            .awaitSingle()
    }

    private final fun makeQuery(
        userId: Long,
        filters: ItemFilters,
    ): Query = Query.query(
        Criteria
            .where("user_id").`is`(userId)
            .and(makeCriteria(filters))
    )

    private final fun makeCriteria(filters: ItemFilters): Criteria {
        val (itemIds, orEquipped) = filters

        if (itemIds.isNotEmpty() && orEquipped != null) {
            return Criteria
                .where("item_id").`in`(itemIds)
                .or("equipped").`is`(orEquipped)
        }

        if (itemIds.isNotEmpty() && orEquipped == null)
            return Criteria.where("item_id").`in`(itemIds)

        if (orEquipped != null) return Criteria.where("equipped").`is`(orEquipped)
        return Criteria.empty()
    }
}
