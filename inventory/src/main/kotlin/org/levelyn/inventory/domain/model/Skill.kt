package org.levelyn.inventory.domain.model

import org.levelyn.inventory.domain.vo.SkillView

class Skill(
    id: Long,
    equipped: Boolean = false,
    isNew: Boolean = true,
) : EquipableBase(id, equipped, isNew) {
    fun toView() = SkillView(id, equipped, isNewOrUpdated)
}
