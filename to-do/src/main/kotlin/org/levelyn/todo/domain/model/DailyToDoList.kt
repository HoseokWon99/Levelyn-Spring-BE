package org.levelyn.todo.domain.model

import org.levelyn.todo.domain.vo.ToDoId
import org.springframework.http.HttpStatus
import org.springframework.web.client.HttpClientErrorException
import java.time.LocalDate

class DailyToDoList private constructor(
    val userId: Long,
    val date: LocalDate,
    private var _toDos: Map<ToDoId, DailyToDo>,
) {
    val toDos: Collection<DailyToDo> get() = _toDos.values

    constructor(
        userId: Long,
        date: LocalDate,
        toDos: Iterable<DailyToDo>,
    ) : this(
        userId = userId,
        date = date,
        _toDos = toDos.associateBy { it.id },
    )

    fun setPriorities(toDoIds: List<ToDoId>) {
        toDoIds.distinct()
            .also {
                if (it.toSet() != _toDos.keys)
                    throw HttpClientErrorException(HttpStatus.BAD_REQUEST, "Invalid toDoIds")
            }
            .forEachIndexed { idx, toDoId ->
                _toDos[toDoId]!!.priority = _toDos.size - idx
            }
    }
}
