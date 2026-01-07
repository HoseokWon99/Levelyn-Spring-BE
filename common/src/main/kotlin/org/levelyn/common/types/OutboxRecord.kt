package org.levelyn.common.types

import org.levelyn.common.annotation.extractor.KafkaTopicExtractor
import org.levelyn.common.annotation.extractor.TargetAggregateIdExtractor
import org.levelyn.common.identifier.TsidGenerator
import java.time.Instant

class OutboxRecord private constructor(
    val id: Long,
    val aggregateId: String,
    val topic: String,
    val payload: Any,
) {
    var published: Boolean = false
        private set
    var publishedAt: Instant? = null
        private set
    var retryCount: Int = 0
        private set

    constructor(
        id: Long,
        aggregateId: String,
        topic: String,
        payload: Any,
        published: Boolean,
        publishedAt: Instant?,
        retryCount: Int,
    ) : this(
        id = id,
        aggregateId = aggregateId,
        topic = topic,
        payload = payload,
    ) {
        this.published = published
        this.publishedAt = publishedAt
        this.retryCount = retryCount
    }

    fun setState(published: Boolean) {
        this.published = published.also {
            if (it) publishedAt = Instant.now()
            else ++retryCount
        }
    }

    companion object {
        fun create(msg: Any): OutboxRecord {
            return OutboxRecord(
                id = TsidGenerator.generate(),
                aggregateId = TargetAggregateIdExtractor.extract(msg).toString(),
                topic = KafkaTopicExtractor.extract(msg),
                payload = msg,
            )
        }
    }
}
