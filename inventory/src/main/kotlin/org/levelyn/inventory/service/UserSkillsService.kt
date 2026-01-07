package org.levelyn.inventory.service

import org.levelyn.inventory.dto.SkillDTO
import org.levelyn.inventory.dto.UserSkillDTO

interface UserSkillsService {
    suspend fun enableSkills(userId: Long, level: Int, atk: Float, will: Float): List<SkillDTO>
    suspend fun getAllSkills(userId: Long): List<UserSkillDTO>
    suspend fun updateEquipped(userId: Long, skillIds: List<Long>)
}
