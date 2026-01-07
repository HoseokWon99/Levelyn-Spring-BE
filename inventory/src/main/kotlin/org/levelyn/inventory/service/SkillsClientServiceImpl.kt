package org.levelyn.inventory.service

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import org.levelyn.inventory.dto.SkillDTO
import org.levelyn.inventory.dto.SkillRequirementDTO
import org.levelyn.game.Skills
import org.levelyn.game.SkillsServiceGrpc
import org.springframework.stereotype.Service

@Service
class SkillsClientServiceImpl(
    private val _skillsStub: SkillsServiceGrpc.SkillsServiceBlockingStub,
) : SkillsClientService {
    override suspend fun fetchSkills(
        skillIds: List<Long>,
        fetchEffect: Boolean,
    ): List<SkillDTO> {
        val reqMsg = Skills.GetSkillByIdsRequest.newBuilder()
            .apply {
                addAllIds(skillIds)
                withEffect = fetchEffect
            }
            .build()

        return CoroutineScope(Dispatchers.IO)
            .async { _skillsStub.getAllSkillsByIds(reqMsg).skillsList.map { it.toDTO()} }
            .await()
    }

    override suspend fun fetchSkills(
        level: Int,
        atk: Float,
        will: Float,
    ): List<SkillDTO> {
        val reqMsg = Skills.GetAllByRequirementRequest.newBuilder()
            .apply {
                this.level = level
                this.attack = atk
                this.will = will
            }
            .build()

        return CoroutineScope(Dispatchers.IO)
            .async { _skillsStub.getAllSkillsByRequirement(reqMsg).skillsList.map { it.toDTO() } }
            .await()
    }

    private companion object {
        fun Skills.Skill.toDTO(): SkillDTO =
            SkillDTO(id, name, description, requirement.toDTO())

        fun Skills.SkillRequirement.toDTO(): SkillRequirementDTO =
            SkillRequirementDTO(minLevel, minAttack,minWill)
    }
}
