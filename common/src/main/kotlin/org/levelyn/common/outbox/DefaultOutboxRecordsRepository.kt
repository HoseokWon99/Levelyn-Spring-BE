package org.levelyn.common.outbox

import kotlinx.coroutines.reactor.awaitSingle
import kotlinx.coroutines.reactor.awaitSingleOrNull
import org.levelyn.common.entity.OutboxRecordEntity
import org.levelyn.common.types.OutboxRecord
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate
import org.springframework.data.relational.core.query.Criteria
import org.springframework.data.relational.core.query.Query
import reactor.core.publisher.Flux
import tools.jackson.databind.ObjectMapper
import kotlin.reflect.KClass

class DefaultOutboxRecordsRepository private constructor(
    private val _template: R2dbcEntityTemplate,
    private val _objectMapper: ObjectMapper,
    private val _payloadClazzMap: Map<String, KClass<*>>,
) : OutboxRecordsRepository {
    override suspend fun save(record: OutboxRecord) {
        val entity = _template.select(OutboxRecordEntity::class.java)
            .matching(Query.query(Criteria.where("id").`is`(record.id)))
            .one()
            .awaitSingleOrNull()

        if (entity == null) {
            _template.insert(OutboxRecordEntity.create(record, _objectMapper))
                .awaitSingle()
        }
        else {
            entity.update(record)
            _template.update(entity).awaitSingle()
        }
    }

    override fun findAllByPublishedIsFalse(): Flux<OutboxRecord> {
        return _template.select(OutboxRecordEntity::class.java)
            .matching(Query.query(Criteria.where("published").`is`(false)))
            .all()
            .filter { _payloadClazzMap.containsKey(it.topic) }
            .map {
                it.toAggregate(
                    objectMapper = _objectMapper,
                    payloadClazz = _payloadClazzMap[it.topic]!!,
                )
            }
    }

    class Builder {
        lateinit var template: R2dbcEntityTemplate
        lateinit var objectMapper: ObjectMapper
        private val _payloadClazzMap: MutableMap<String, KClass<*>> = HashMap()
        fun payloadClazz(topic: String, clazz: KClass<*>) = apply { _payloadClazzMap[topic] = clazz }
        fun payloadClazz(entries: Iterable<Pair<String, KClass<*>>>) = apply { _payloadClazzMap.putAll(entries) }
        fun build() = DefaultOutboxRecordsRepository(template, objectMapper, _payloadClazzMap)
    }
}
