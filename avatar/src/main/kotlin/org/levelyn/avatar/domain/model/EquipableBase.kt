package org.levelyn.avatar.domain.model

import org.levelyn.common.types.IdentifiableBase

abstract class EquipableBase(
    val id: Long,
    private var _equipped: Boolean,
    private val _isNew: Boolean,
) : IdentifiableBase() {
    override val identifier: Long get() = id
    private var _isUpdated: Boolean = false

    var equipped: Boolean
        get() = _equipped
        set(value) {
            if (value != _equipped) _isUpdated = !_isUpdated
            _equipped = value
        }

    val isNewOrUpdated: Boolean get() = _isNew || _isUpdated
}
