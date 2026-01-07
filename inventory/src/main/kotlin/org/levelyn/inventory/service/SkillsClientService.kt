package org.levelyn.inventory.service

import org.levelyn.inventory.dto.SkillDTO

interface SkillsClientService {
    suspend fun fetchSkills(
        skillIds: List<Long>,
        fetchEffect: Boolean = false,
    ): List<SkillDTO>

    suspend fun fetchSkills(
        level: Int,
        atk: Float,
        will: Float,
    ): List<SkillDTO>
}
