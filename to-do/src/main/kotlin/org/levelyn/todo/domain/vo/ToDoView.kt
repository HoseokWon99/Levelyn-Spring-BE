package org.levelyn.todo.domain.vo

import java.time.Instant
import java.time.LocalDate

data class ToDoView(
    val id: ToDoId,
    val userId: Long,
    val repeated: Boolean,
    val date: LocalDate,
    val description: String,
    val completed: Boolean,
    val completedAt: Instant?,
    val success: Boolean,
)
