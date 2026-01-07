package org.levelyn.resources.service

import org.levelyn.game.Skills

interface SkillsService {
    suspend fun getSkills(ids: List<Long>, withEffect: Boolean): List<Skills.Skill>
    suspend fun getSkills(level: Int, attack: Float, will: Float): List<Skills.Skill>
}
