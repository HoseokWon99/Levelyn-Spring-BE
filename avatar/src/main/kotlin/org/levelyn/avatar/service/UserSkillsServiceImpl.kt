package org.levelyn.avatar.service

import org.levelyn.avatar.domain.repository.SkillInventoriesRepository
import org.levelyn.avatar.dto.SkillDTO
import org.levelyn.avatar.dto.SkillFilters
import org.levelyn.avatar.dto.UserSkillDTO
import org.springframework.stereotype.Service

@Service
class UserSkillsServiceImpl(
    private val _inventoriesRepo: SkillInventoriesRepository,
    private val _skillsClient: SkillsClientService,
) : UserSkillsService {
    override suspend fun addSkills(
        userId: Long,
        skillIds: List<Long>
    ): List<SkillDTO> {
        val inventory = _inventoriesRepo.findBy(userId, SkillFilters(skillIds))

        val newSkills = _skillsClient.fetchSkills(skillIds)
            .apply { forEach { (id) -> inventory.addSkill(id) } }

        _inventoriesRepo.save(inventory)
        return newSkills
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
}
