package org.levelyn.avatar.service

import org.levelyn.avatar.dto.SkillDTO
import org.levelyn.avatar.dto.UserSkillDTO

interface UserSkillsService {
    suspend fun addSkills(userId: Long, skillIds: List<Long>): List<SkillDTO>
    suspend fun getAllSkills(userId: Long): List<UserSkillDTO>
    suspend fun updateEquipped(userId: Long, skillIds: List<Long>)
}
