package org.levelyn.avatar.domain.model

import org.levelyn.avatar.domain.vo.ItemView

class Item(
    id: Long,
    val type: String,
    equipped: Boolean = false,
    isNew: Boolean = true,
) : EquipableBase(id, equipped, isNew) {
    fun toView() = ItemView(id, type, equipped, isNewOrUpdated)
}
