package org.levelyn.inventory.domain.factory

import org.levelyn.inventory.domain.model.SkillInventory
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component

@Component
class SkillInventoryFactoryImpl(
    @param:Value($$"${app.inventory.skill-slot-capacity}")
    private val _capacity: Int,
) : SkillInventoryFactory {
    override fun create(
        userId: Long,
        skills: Iterable<Pair<Long, Boolean>>
    ): SkillInventory {
        return SkillInventory(userId, skills, _capacity)
    }
}
