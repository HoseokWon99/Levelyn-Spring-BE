package org.levelyn.todo.domain.repository

import org.levelyn.todo.domain.model.RepeatedToDo

interface RepeatedToDosRepository {
    suspend fun save(toDo: RepeatedToDo)
    suspend fun findById(id: Long): RepeatedToDo?
}
