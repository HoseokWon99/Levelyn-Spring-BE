package org.levelyn.common.kafka

interface KafkaEventListener<T> {
    suspend fun listen(msg: T)
}
