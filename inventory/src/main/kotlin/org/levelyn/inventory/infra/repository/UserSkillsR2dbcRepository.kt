package org.levelyn.inventory.infra.repository

import org.levelyn.inventory.infra.entity.UserSkillEntity
import org.levelyn.inventory.infra.entity.UserSkillEntityId
import org.springframework.data.repository.reactive.ReactiveCrudRepository
import reactor.core.publisher.Flux

interface UserSkillsR2dbcRepository : ReactiveCrudRepository<UserSkillEntity, UserSkillEntityId> {
    fun findAllByIdUserId(userId: Long): Flux<UserSkillEntity>
    fun findAllByIdInAndEquipped(ids: List<UserSkillEntityId>, equipped: Boolean): Flux<UserSkillEntity>
    fun findAllByIdUserIdAndEquipped(userId: Long, equipped: Boolean): Flux<UserSkillEntity>
    fun findAllByIdInOrIdUserIdAndEquippedIsTrue(ids: List<UserSkillEntityId>, userId: Long): Flux<UserSkillEntity>
}
