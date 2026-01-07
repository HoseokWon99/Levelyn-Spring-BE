package org.levelyn.inventory.domain.event

data class UserStatExpUpdatedEvent(
    val userId: Long,
    val level: Int,
    val exp: Float,
)
