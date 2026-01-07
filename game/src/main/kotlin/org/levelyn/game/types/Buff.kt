package org.levelyn.game.types

@JvmInline
value class Buff(val value: Float) {
    fun applyTo(x: Float): Float = x * (1f + value / 100f)
}
