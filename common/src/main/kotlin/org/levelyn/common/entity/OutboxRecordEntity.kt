package org.levelyn.common.entity

import org.levelyn.common.types.OutboxRecord
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Table
import tools.jackson.databind.ObjectMapper
import java.time.Instant
import kotlin.reflect.KClass

@Table("outbox_records")
class OutboxRecordEntity(
    @Id
    val id: Long,
    @Column("aggregate_id")
    val aggregateId: String,
    @Column
    val topic: String,
    @Column
    val payload: String,
    @Column
    var published: Boolean = false,
    @Column("published_at")
    var publishedAt: Instant? = null,
    @Column("retry_count")
    var retryCount: Int = 0,
    isNew: Boolean = false,
) : MutableEntityBase(isNew) {
    override val identifier: Long get() = id

    fun update(record: OutboxRecord) {
        published = record.published
        publishedAt = record.publishedAt
        retryCount = record.retryCount
    }

    fun toAggregate(
        objectMapper: ObjectMapper,
        payloadClazz: KClass<*>,
    ): OutboxRecord {
        return OutboxRecord(
            id = id,
            aggregateId = aggregateId,
            topic = topic,
            payload = objectMapper.readValue(payload, payloadClazz.java),
            published = published,
            publishedAt = publishedAt,
            retryCount = retryCount
        )
    }

    companion object {
        fun create(record: OutboxRecord, objectMapper: ObjectMapper): OutboxRecordEntity {
            return OutboxRecordEntity(
                id = record.id,
                aggregateId = record.aggregateId,
                topic = record.topic,
                payload = objectMapper.writeValueAsString(record),
                published = record.published,
                publishedAt = record.publishedAt,
                retryCount = record.retryCount,
            )
        }
    }
}
