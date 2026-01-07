package org.levelyn.resources.service

import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.toList
import org.levelyn.game.Skills
import org.levelyn.resources.mapper.SkillMapper
import org.levelyn.resources.repository.SkillsRepository
import org.springframework.stereotype.Service

@Service
class SkillsServiceImpl(
    private val _skillsRepo: SkillsRepository,
    private val _mapper: SkillMapper,
) : SkillsService {
    override suspend fun getSkills(
        ids: List<Long>,
        withEffect: Boolean
    ): List<Skills.Skill> {
        return _skillsRepo.findAllBy(ids)
            .map { _mapper.entityToMessage(it, withEffect) }
            .toList()
    }

    override suspend fun getSkills(
        level: Int,
        attack: Float,
        will: Float,
    ): List<Skills.Skill> {
        return _skillsRepo.findAllBy(level = level, attack = attack, will = will)
            .map { _mapper.entityToMessage(it) }
            .toList()
    }
}
