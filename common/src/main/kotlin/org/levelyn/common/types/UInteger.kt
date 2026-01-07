package org.levelyn.common.types

import kotlin.math.max

@JvmInline
value class UInteger(val value: Int) : Comparable<UInteger> {
    init { require(value >= 0) }

    operator fun plus(value: Int): UInteger = UInteger(this.value + value)
    operator fun plus(other: UInteger): UInteger = this + other.value

    operator fun minus(value: Int): UInteger = UInteger(max(this.value - value, 0))
    operator fun minus(other: UInteger): UInteger = this - other.value

    operator fun times(value: Int): UInteger = UInteger(this.value * value)
    operator fun times(other: UInteger): UInteger = this * other.value

    operator fun div(value: Int): UInteger = UInteger(this.value / value)
    operator fun div(other: UInteger): UInteger = this / other.value

    operator fun rem(value: Int): UInteger = UInteger(this.value % value)
    operator fun rem(other: UInteger): UInteger = this % other.value

    operator fun inc(): UInteger = UInteger(this.value + 1)
    operator fun dec(): UInteger = UInteger(max(this.value - 1, 0))

    override fun compareTo(other: UInteger): Int = this.value.compareTo(other.value)
    fun isZero(): Boolean = this.value == 0

    companion object {
        val ZERO = UInteger(0)
    }
}
