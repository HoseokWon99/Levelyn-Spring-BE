package org.levelyn.inventory.domain.model

import org.levelyn.inventory.domain.vo.ItemView

class Item(
    id: Long,
    val type: String,
    equipped: Boolean = false,
    isNew: Boolean = true,
) : EquipableBase(id, equipped, isNew) {
    fun toView() = ItemView(id, type, equipped, isNewOrUpdated)
}
