package org.levelyn.game.types

import kotlin.math.max

@JvmInline
value class Level(val value: Int) : Comparable<Level> {
    operator fun plus(delta: Int): Level = Level(max(value + delta, MIN))
    operator fun minus(delta: Int): Level = this + (-delta)
    operator fun inc(): Level = this + 1
    operator fun dec(): Level = this - 1
    override fun compareTo(other: Level): Int = this.value.compareTo(other.value)

    companion object {
        private const val MIN = 1
        val STARTING_LEVEL = Level(MIN)
    }
}
