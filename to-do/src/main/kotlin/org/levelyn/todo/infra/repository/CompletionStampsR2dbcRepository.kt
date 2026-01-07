package org.levelyn.todo.infra.repository

import org.levelyn.todo.infra.entity.CompletionStampEntity
import org.levelyn.todo.infra.entity.CompletionStampEntityId
import org.springframework.data.repository.reactive.ReactiveCrudRepository

interface CompletionStampsR2dbcRepository
    : ReactiveCrudRepository<CompletionStampEntity, CompletionStampEntityId>
