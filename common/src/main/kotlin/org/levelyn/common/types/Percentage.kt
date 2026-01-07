package org.levelyn.common.types

@JvmInline
value class Percentage(val value: Float) {
    fun addTo(x: Float): Float = x * (1f + value / 100f)
}
