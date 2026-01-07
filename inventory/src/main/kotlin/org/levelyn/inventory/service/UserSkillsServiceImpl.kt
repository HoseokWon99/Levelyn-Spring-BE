package org.levelyn.inventory.service

import org.levelyn.common.event.inventory.SkillsEnabledEvent
import org.levelyn.common.outbox.OutboxService
import org.levelyn.inventory.domain.repository.SkillInventoriesRepository
import org.levelyn.inventory.dto.SkillDTO
import org.levelyn.inventory.dto.SkillFilters
import org.levelyn.inventory.dto.UserSkillDTO
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import kotlin.collections.forEach

@Service
class UserSkillsServiceImpl(
    private val _inventoriesRepo: SkillInventoriesRepository,
    private val _skillsClient: SkillsClientService,
    private val _outboxService: OutboxService,
) : UserSkillsService {
    @Transactional
    override suspend fun enableSkills(
        userId: Long,
        level: Int,
        atk: Float,
        will: Float,
    ): List<SkillDTO> {
        val skills = _skillsClient.fetchSkills(level, atk, will)
        addSkills(userId, skills.map { it.id })

        _outboxService.enqueue(
            SkillsEnabledEvent(
                userId = userId,
                enabledSkills = skills.map {
                    SkillsEnabledEvent.EnabledSkill(it.id, it.name)
                },
            )
        )

        return skills
    }

    override suspend fun getAllSkills(userId: Long): List<UserSkillDTO> {
        val equippedMap = _inventoriesRepo.findBy(userId)
            .skills.associate { it.id to it.equipped }

        return _skillsClient
            .fetchSkills(equippedMap.keys.toList())
            .asSequence()
            .filter { equippedMap.containsKey(it.id) }
            .map { UserSkillDTO(it, equippedMap[it.id]!!) }
            .toList()
    }

    override suspend fun updateEquipped(userId: Long, skillIds: List<Long>) {
        val inventory = _inventoriesRepo.findBy(userId, SkillFilters(skillIds, true))
        skillIds.forEach(inventory::updateSlot)
        _inventoriesRepo.save(inventory)
    }

    private final suspend fun addSkills(userId: Long, skillIds: List<Long>) {
        _inventoriesRepo.findBy(userId, SkillFilters(skillIds))
            .apply { skillIds.forEach(this::addSkill) }
            .let { _inventoriesRepo.save(it) }
    }
}
