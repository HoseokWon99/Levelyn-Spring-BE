package org.levelyn.inventory.domain.factory

import org.levelyn.inventory.domain.model.SkillInventory


interface SkillInventoryFactory {
    fun create(
        userId: Long,
        skills: Iterable<Pair<Long, Boolean>>,
    ) : SkillInventory
}
