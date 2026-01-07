package org.levelyn.todo.domain.vo

import kotlin.math.abs

@JvmInline
value class ToDoId(val value: Long) {
    fun parse(): Pair<Long, Boolean> = abs(value) to (value < 0)

    companion object {
        fun createSingle(id: Long) : ToDoId = ToDoId(id)
        fun createRepeated(id: Long): ToDoId = ToDoId(id * -1)
    }
}
