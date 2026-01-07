package org.levelyn.todo.domain.repository

import kotlinx.coroutines.reactor.awaitSingle
import kotlinx.coroutines.reactor.awaitSingleOrNull
import org.levelyn.todo.domain.model.CompletionStamp
import org.levelyn.todo.domain.model.RepeatedToDo
import org.levelyn.todo.domain.vo.RepeatPeriod
import org.levelyn.todo.infra.entity.CompletionStampEntity
import org.levelyn.todo.infra.entity.CompletionStampEntityId
import org.levelyn.todo.infra.entity.RepeatRuleEntity
import org.levelyn.todo.infra.repository.CompletionStampsR2dbcRepository
import org.levelyn.todo.infra.repository.RepeatRulesR2dbcRepository
import org.springframework.stereotype.Repository
import org.springframework.transaction.annotation.Transactional
import reactor.core.publisher.Mono
import java.time.LocalDate

@Repository
class RepeatedToDosRepositoryImpl(
    private val _repeatRepo: RepeatRulesR2dbcRepository,
    private val _stampsRepo: CompletionStampsR2dbcRepository,
) : RepeatedToDosRepository {
    @Transactional
    override suspend fun save(toDo: RepeatedToDo) {
        if (!toDo.newOrUpdated) return

        _repeatRepo.save(toDo.toEntity())
            .then(Mono.just(toDo))
            .filter { it.dailyStamp != null && it.dailyStamp!!.isNew() }
            .map { it.dailyStamp!!.toEntity() }
            .flatMap(_stampsRepo::save)
            .awaitSingle()
    }

    override suspend fun findById(id: Long): RepeatedToDo? {
        val entity = _repeatRepo.findById(id).awaitSingleOrNull() ?: return null

        val stamp = _stampsRepo
            .findById(CompletionStampEntityId(repeatId = id))
            .map { it.toAggregate() }
            .awaitSingleOrNull()

        return entity.toAggregate(stamp)
    }

    private companion object {
        fun RepeatedToDo.toEntity(): RepeatRuleEntity {
            return  RepeatRuleEntity(
                id = id,
                userId = userId,
                since = period.since.toString(),
                until = period.until?.toString(),
                amount = amount,
                unit = unit,
                description = description,
                isNew = isNew(),
            )
        }
        fun RepeatRuleEntity.toAggregate(stamp: CompletionStamp?): RepeatedToDo {
            return RepeatedToDo(
                id = id,
                userId = userId,
                period = RepeatPeriod.of(
                    since = LocalDate.parse(since),
                    until = until?.let(LocalDate::parse),
                ),
                amount = amount,
                unit = unit,
                description = description,
                dailyStamp = stamp,
            )
        }

        fun CompletionStamp.toEntity(): CompletionStampEntity =
            CompletionStampEntity(repeatId, date, isNew())

        fun CompletionStampEntity.toAggregate(): CompletionStamp =
            CompletionStamp(repeatId!!, LocalDate.parse(date!!))
    }
}
