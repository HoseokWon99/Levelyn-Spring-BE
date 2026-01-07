package org.levelyn.resources.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.reactive.asFlow
import org.levelyn.resources.domain.Skill
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate
import org.springframework.data.relational.core.query.Criteria
import org.springframework.data.relational.core.query.Query
import org.springframework.stereotype.Repository

@Repository
class SkillsRepositoryImpl(
    private val _template: R2dbcEntityTemplate,
) : SkillsRepository {
    override fun findAllBy(
        ids: List<Long>,
        level: Int?,
        attack: Float?,
        will: Float?,
    ): Flow<Skill> {
        return _template.select(Skill::class.java)
            .matching(makeQuery(ids, level, attack, will))
            .all()
            .asFlow()
    }

    private final fun makeQuery(
        ids: List<Long>,
        level: Int?,
        attack: Float?,
        will: Float?,
    ): Query {
        val criteria = Criteria.empty()
        if (ids.isNotEmpty()) criteria.and("id").`in`(ids)
        level?.let { criteria.and("minLevelRequired").lessThanOrEquals(it) }
        attack?.let { criteria.and("minAttackRequired").lessThanOrEquals(it) }
        will?.let { criteria.and("minWillRequired").lessThanOrEquals(it) }
        return Query.query(criteria)
    }
}
