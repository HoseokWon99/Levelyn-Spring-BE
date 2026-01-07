package org.levelyn.inventory.infra.repository

import org.levelyn.inventory.infra.entity.UserItemEntity
import org.levelyn.inventory.infra.entity.UserItemEntityId
import org.springframework.data.repository.reactive.ReactiveCrudRepository
import reactor.core.publisher.Flux

interface UserItemsR2dbcRepository : ReactiveCrudRepository<UserItemEntity, UserItemEntityId> {
    fun findAllByIdUserId(userId: Long): Flux<UserItemEntity>
    fun findAllByIdUserIdAndEquipped(userId: Long, equipped: Boolean): Flux<UserItemEntity>
    fun findAllByIdInAndEquipped(ids: List<UserItemEntityId>, equipped: Boolean): Flux<UserItemEntity>
    fun findAllByIdInOrIdUserIdAndEquippedIsTrue(ids: List<UserItemEntityId>, userId: Long): Flux<UserItemEntity>
}
