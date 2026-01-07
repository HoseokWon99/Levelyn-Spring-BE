package org.levelyn.todo.infra.repository

import org.levelyn.todo.infra.entity.RepeatRuleEntity
import org.springframework.data.repository.reactive.ReactiveCrudRepository
import reactor.core.publisher.Flux

interface RepeatRulesR2dbcRepository : ReactiveCrudRepository<RepeatRuleEntity, Long> {
    fun findAllByUserId(userId: Long): Flux<RepeatRuleEntity>
}
