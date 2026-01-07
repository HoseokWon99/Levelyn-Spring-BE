package org.levelyn.todo.domain.model

import org.levelyn.common.types.IdentifiableBase
import org.levelyn.todo.domain.vo.ToDoId

class DailyToDo(
    val id: ToDoId,
    val repeated: Boolean,
    val description: String,
    val completed: Boolean,
    var priority: Int,
) : IdentifiableBase(), Comparable<DailyToDo> {
    override val identifier: ToDoId get() = id
    override fun compareTo(other: DailyToDo): Int = priority.compareTo(other.priority)

    companion object {
        fun createSingle(
            id: Long,
            description: String,
            completed: Boolean,
            priority: Int,
        ) : DailyToDo = DailyToDo(
            id = ToDoId.createSingle(id),
            repeated = false,
            description = description,
            completed = completed,
            priority = priority,
        )

        fun createRepeated(
            id: Long,
            description: String,
            completed: Boolean,
            priority: Int,
        ) : DailyToDo = DailyToDo(
            id = ToDoId.createRepeated(id),
            repeated = true,
            description = description,
            completed = completed,
            priority = priority,
        )
    }
}
