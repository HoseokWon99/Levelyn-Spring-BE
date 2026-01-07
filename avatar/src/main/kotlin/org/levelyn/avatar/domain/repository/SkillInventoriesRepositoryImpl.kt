package org.levelyn.avatar.domain.repository

import kotlinx.coroutines.reactive.awaitSingle
import org.levelyn.avatar.domain.factory.SkillInventoryFactory
import org.levelyn.avatar.domain.model.SkillInventory
import org.levelyn.avatar.dto.SkillFilters
import org.levelyn.avatar.infra.entity.UserSkillEntity
import org.levelyn.avatar.infra.entity.UserSkillEntityId
import org.levelyn.avatar.infra.repository.UserSkillsR2dbcRepository
import org.springframework.stereotype.Repository
import reactor.core.publisher.Flux

@Repository
class SkillInventoriesRepositoryImpl(
    private val _userSkillsRepo: UserSkillsR2dbcRepository,
    private val _factory: SkillInventoryFactory,
) : SkillInventoriesRepository {
    override suspend fun save(inventory: SkillInventory) {
        Flux.fromIterable(inventory.skills)
            .filter { it.isNewOrUpdated }
            .map { UserSkillEntity(inventory.userId, it.id, it.equipped) }
            .let(_userSkillsRepo::saveAll)
    }

    override suspend fun findBy(userId: Long, filters: SkillFilters): SkillInventory {
        val (skillIds, orEquipped) = filters

        val entities = if (skillIds.isEmpty()) {
            if (orEquipped == null) _userSkillsRepo.findAllByIdUserId(userId)
            else _userSkillsRepo.findAllByIdUserIdAndEquipped(userId, orEquipped)
        }
        else {
            val ids = skillIds.map { UserSkillEntityId(userId, it) }
            if (orEquipped == null) _userSkillsRepo.findAllById(ids)
            else _userSkillsRepo.findAllByIdInAndEquipped(ids, orEquipped)
        }

        return entities
            .map { it.skillId!! to it.equipped }
            .collectList()
            .map { _factory.create(userId, it) }
            .awaitSingle()
    }
}
