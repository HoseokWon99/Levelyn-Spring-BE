package org.levelyn.common.outbox

import kotlinx.coroutines.flow.map
import kotlinx.coroutines.future.await
import kotlinx.coroutines.reactive.asFlow
import org.levelyn.common.types.OutboxRecord
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.transaction.annotation.Transactional

open class DefaultOutboxService private constructor(
    private val _recordsRepo: OutboxRecordsRepository,
    private val _kafka: KafkaTemplate<String, Any>,
) : OutboxService {
    override suspend fun enqueue(msg: Any) {
        _recordsRepo.save(OutboxRecord.create(msg))
    }

    @Transactional
    override suspend fun publishAll() {
        _recordsRepo.findAllByPublishedIsFalse()
            .asFlow()
            .map(::publish)
            .map(_recordsRepo::save)
            .collect {}
    }

    private suspend fun publish(record: OutboxRecord) : OutboxRecord {
        return _kafka.send(record.topic, record.payload)
            .runCatching { await() }
            .isSuccess
            .let { record.apply { setState(published = it) } }
    }

    class Builder {
        lateinit var recordsRepository: OutboxRecordsRepository
        lateinit var kafkaTemplate: KafkaTemplate<String, Any>
        fun build() = DefaultOutboxService(recordsRepository, kafkaTemplate)
    }
}
