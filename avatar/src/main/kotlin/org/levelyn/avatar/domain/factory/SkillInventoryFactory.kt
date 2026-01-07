package org.levelyn.avatar.domain.factory

import org.levelyn.avatar.domain.model.SkillInventory

interface SkillInventoryFactory {
    fun create(
        userId: Long,
        skills: Iterable<Pair<Long, Boolean>>,
    ) : SkillInventory
}
