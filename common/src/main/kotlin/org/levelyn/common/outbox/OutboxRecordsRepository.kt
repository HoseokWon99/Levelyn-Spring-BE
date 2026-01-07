package org.levelyn.common.outbox

import org.levelyn.common.types.OutboxRecord
import reactor.core.publisher.Flux

interface OutboxRecordsRepository {
    suspend fun save(record: OutboxRecord)
    fun findAllByPublishedIsFalse(): Flux<OutboxRecord>
}
