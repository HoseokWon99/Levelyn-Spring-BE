package org.levelyn.todo.domain.repository

import org.levelyn.todo.domain.model.DailyToDoList
import java.time.LocalDate

interface DailyToDoListsRepository {
    suspend fun save(list: DailyToDoList)
    suspend fun findByUserIdAndDate(userId: Long, date: LocalDate): DailyToDoList
}
