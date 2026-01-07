package org.levelyn.game.types

@JvmInline
value class Stat(val value: Float) {
    init { require(value >= 0f) }

    operator fun plus(value: Float): Stat = Stat(this.value + value)
    operator fun plus(value: Double): Stat = this + value.toFloat()
    operator fun plus(other: Stat): Stat = this + other.value

    operator fun minus(value: Float): Stat = Stat(this.value - value)
    operator fun minus(value: Double): Stat = this - value.toFloat()
    operator fun minus(other: Stat): Stat = this - other.value

    operator fun times(value: Float): Stat = Stat(this.value * value)
    operator fun times(value: Double): Stat = this * value.toFloat()
    operator fun times(other: Stat): Stat = this * other.value

    operator fun div(value: Float): Stat = Stat(this.value / value)
    operator fun div(value: Double): Stat = this / value.toFloat()
    operator fun div(other: Stat): Stat = this / other.value
}
