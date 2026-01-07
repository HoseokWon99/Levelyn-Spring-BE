package org.levelyn.avatar.infra.repository

import org.levelyn.avatar.infra.entity.PenaltyEntity
import org.springframework.data.repository.reactive.ReactiveCrudRepository
import reactor.core.publisher.Flux

interface PenaltiesR2dbcRepository : ReactiveCrudRepository<PenaltyEntity, Long> {
    fun findAllByUserId(userId: Long): Flux<PenaltyEntity>
}
