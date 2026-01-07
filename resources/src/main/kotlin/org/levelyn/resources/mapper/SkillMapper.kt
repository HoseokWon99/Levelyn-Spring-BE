package org.levelyn.resources.mapper

import org.levelyn.game.Skills
import org.levelyn.resources.domain.Skill

interface SkillMapper {
    fun entityToMessage(skill: Skill, withEffect: Boolean = false): Skills.Skill
}
