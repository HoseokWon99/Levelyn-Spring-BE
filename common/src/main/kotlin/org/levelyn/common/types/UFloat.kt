package org.levelyn.common.types

@JvmInline
value class UFloat(val value: Float) {
    init { require(value >= 0f) }
    operator fun plus(value: Float): UFloat = UFloat(this.value + value)
}
