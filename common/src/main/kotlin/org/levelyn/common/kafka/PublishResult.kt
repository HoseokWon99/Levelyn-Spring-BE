package org.levelyn.common.kafka

data class PublishResult(
    val topic: String,
    val error: Throwable? = null,
)
