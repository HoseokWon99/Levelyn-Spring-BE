package org.levelyn.todo.domain.repository

import org.levelyn.todo.domain.model.DailyToDoList
import org.levelyn.todo.infra.entity.RepeatRuleEntity
import org.levelyn.todo.infra.repository.RepeatRulesR2dbcRepository
import org.levelyn.todo.infra.repository.ToDosR2dbcRepository
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate
import org.springframework.stereotype.Repository
import java.time.LocalDate

@Repository
class DailyToDoListsRepositoryImpl(
    private val _toDosRepo: ToDosR2dbcRepository,
    private val _repeatRepo: RepeatRulesR2dbcRepository,
    private val _template: R2dbcEntityTemplate,

) : DailyToDoListsRepository {
    override suspend fun save(list: DailyToDoList) {
        TODO("Not yet implemented")
    }

    override suspend fun findByUserIdAndDate(
        userId: Long,
        date: LocalDate
    ): DailyToDoList {
        val dateStr = date.toString()
    }

    private final suspend fun searchRepeated(
        userId: Long,
        date: LocalDate,
    ) : List<Pair<RepeatRuleEntity, Boolean>> {


    }
}
