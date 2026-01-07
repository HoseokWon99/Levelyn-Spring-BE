package org.levelyn.inventory.config

import org.levelyn.common.event.inventory.ItemsAddedEvent
import org.levelyn.common.event.inventory.SkillsEnabledEvent
import org.levelyn.common.outbox.DefaultOutboxRecordsRepository
import org.levelyn.common.outbox.DefaultOutboxService
import org.levelyn.common.outbox.OutboxRecordsRepository
import org.levelyn.common.outbox.OutboxService
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate
import org.springframework.kafka.core.KafkaTemplate
import tools.jackson.databind.ObjectMapper

@Configuration
class OutboxConfig {
    @Bean
    fun outboxRecordsRepository(template: R2dbcEntityTemplate): OutboxRecordsRepository {
        return DefaultOutboxRecordsRepository.Builder()
            .apply {
                this.template = template
                this.objectMapper = ObjectMapper()
            }
            .payloadClazz(
                listOf(
                    "skills-enabled" to SkillsEnabledEvent::class,
                    "items-added" to ItemsAddedEvent::class,
                )
            )
            .build()
    }

    @Bean
    fun outboxService(
        outboxRecordsRepository: OutboxRecordsRepository,
        kafkaTemplate: KafkaTemplate<String, Any>,
    ) : OutboxService {
        return DefaultOutboxService.Builder()
            .apply {
                this.recordsRepository = outboxRecordsRepository
                this.kafkaTemplate = kafkaTemplate
            }
            .build()
    }
}
