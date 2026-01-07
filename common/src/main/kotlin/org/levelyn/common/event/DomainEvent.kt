package org.levelyn.common.event

data class DomainEvent<T : Any>(
    val id: Long,
    val topic: String,
    val payload: T,
)
