package org.levelyn.avatar.domain.event

data class UserStatExpUpdatedEvent(
    val userId: Long,
    val level: Int,
    val exp: Float,
)
