package org.levelyn.common.types

abstract class IdentifiableBase {
    protected abstract val identifier: Any?

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null) return false
        return isSameClass(other) && identifier == (other as IdentifiableBase).identifier
    }

    override fun hashCode(): Int = identifier?.hashCode() ?: 0

    protected open fun isSameClass(other: Any): Boolean =
        this::class == other::class
}
