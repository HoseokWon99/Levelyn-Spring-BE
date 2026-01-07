package org.levelyn.resources.repository

import kotlinx.coroutines.flow.Flow
import org.levelyn.resources.domain.Skill

interface SkillsRepository {
    fun findAllBy(
        ids: List<Long> = emptyList(),
        level: Int? = null,
        attack: Float? = null,
        will: Float? = null,
    ): Flow<Skill>
}
