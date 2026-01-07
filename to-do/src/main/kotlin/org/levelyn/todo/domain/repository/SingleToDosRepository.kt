package org.levelyn.todo.domain.repository

import org.levelyn.todo.domain.model.SingleToDo

interface SingleToDosRepository {
    suspend fun save(toDo: SingleToDo)
    suspend fun findById(id: Long): SingleToDo?
}
