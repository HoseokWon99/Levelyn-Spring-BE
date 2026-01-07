package org.levelyn.avatar.service

import org.levelyn.avatar.dto.SkillDTO

interface SkillsClientService {
    suspend fun fetchSkills(
        skillIds: List<Long>,
        fetchEffect: Boolean = false,
    ): List<SkillDTO>
}
