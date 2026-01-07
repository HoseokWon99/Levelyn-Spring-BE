package org.levelyn.common.aggregate

import org.levelyn.common.types.IdentifiableBase

abstract class AggregateBase(
    private val _new: Boolean,
) : IdentifiableBase() {
    fun isNew(): Boolean = _new
    var updated: Boolean = false
        protected set
    val newOrUpdated: Boolean get() = _new || updated
}
