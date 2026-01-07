package org.levelyn.inventory.domain.repository

import kotlinx.coroutines.reactor.awaitSingle
import org.levelyn.inventory.domain.factory.SkillInventoryFactory
import org.levelyn.inventory.domain.model.SkillInventory
import org.levelyn.inventory.dto.SkillFilters
import org.levelyn.inventory.infra.entity.UserSkillEntity
import org.levelyn.inventory.infra.repository.UserSkillsR2dbcRepository
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate
import org.springframework.data.relational.core.query.Criteria
import org.springframework.data.relational.core.query.Query
import org.springframework.stereotype.Repository
import reactor.core.publisher.Flux

@Repository
class SkillInventoriesRepositoryImpl(
    private val _userSkillsRepo: UserSkillsR2dbcRepository,
    private val _factory: SkillInventoryFactory,
    private val _template: R2dbcEntityTemplate,
) : SkillInventoriesRepository {
    override suspend fun save(inventory: SkillInventory) {
        Flux.fromIterable(inventory.skills)
            .filter { it.isNewOrUpdated }
            .map {
                UserSkillEntity(
                    userId = inventory.userId,
                    skillId = it.id,
                    equipped = it.equipped,
                    isNew = it.isNew,
                )
            }
            .let(_userSkillsRepo::saveAll)
            .count()
            .awaitSingle()
    }

    override suspend fun findBy(userId: Long, filters: SkillFilters): SkillInventory {
       return _template
           .select(UserSkillEntity::class.java)
           .matching(makeQuery(userId, filters))
           .all()
           .map { it.skillId!! to it.equipped }
           .collectList()
           .map { _factory.create(userId, it) }
           .awaitSingle()
    }

    private final fun makeQuery(
        userId: Long,
        filters: SkillFilters,
    ): Query = Query.query(
        Criteria
            .where("user_id").`is`(userId)
            .and(makeCriteria(filters))
    )

    private final fun makeCriteria(filters: SkillFilters): Criteria {
        val (skillIds, orEquipped) = filters

        if (skillIds.isNotEmpty() && orEquipped != null) {
            return Criteria
                .where("skill_id").`in`(skillIds)
                .and("equipped").`is`(orEquipped)
        }

        if (skillIds.isNotEmpty()) return Criteria.where("skill_id").`in`(skillIds)
        if (orEquipped != null) return Criteria.where("equipped").`is`(orEquipped)
        return Criteria.empty()
    }
}
