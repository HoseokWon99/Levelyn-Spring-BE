package org.levelyn.common.kafka

interface KafkaEventPublisher {
    suspend fun publish(msg: Any) : PublishResult
}
