package org.levelyn.inventory.domain.model

import org.levelyn.common.types.IdentifiableBase

abstract class EquipableBase(
    val id: Long,
    private var _equipped: Boolean,
    val isNew: Boolean,
) : IdentifiableBase() {
    override val identifier: Long get() = id

    var isUpdated: Boolean = false
        private set

    var equipped: Boolean
        get() = _equipped
        set(value) {
            if (value != _equipped) isUpdated = !isUpdated
            _equipped = value
        }

    val isNewOrUpdated: Boolean get() = isNew || isUpdated
}
