package org.levelyn.todo.domain.repository

import kotlinx.coroutines.reactor.awaitSingle
import kotlinx.coroutines.reactor.awaitSingleOrNull
import org.levelyn.todo.domain.model.SingleToDo
import org.levelyn.todo.infra.entity.ToDoEntity
import org.levelyn.todo.infra.repository.ToDosR2dbcRepository
import org.springframework.stereotype.Repository
import reactor.core.publisher.Mono
import java.time.LocalDate

@Repository
class SingleToDosRepositoryImpl(
    private val _toDosRepo: ToDosR2dbcRepository,
) : SingleToDosRepository {
    override suspend fun save(toDo: SingleToDo) {
        Mono.just(toDo)
            .filter { it.newOrUpdated }
            .map { it.toEntity() }
            .flatMap(_toDosRepo::save)
            .awaitSingle()
    }

    override suspend fun findById(id: Long): SingleToDo? {
        return _toDosRepo.findById(id)
            .map { it.toAggregate() }
            .awaitSingleOrNull()
    }

    private companion object {
        fun SingleToDo.toEntity(): ToDoEntity {
            return ToDoEntity(
                id = id,
                userId = userId,
                repeatId = repeatId,
                date = date.toString(),
                description = description,
                completed = completed,
                isNew = isNew()
            )
        }

        fun ToDoEntity.toAggregate(): SingleToDo {
            return SingleToDo(
                id = id,
                userId = userId,
                repeatId = repeatId,
                date = date.let(LocalDate::parse),
                description = description,
                completed = completed,
            )
        }
    }
}
