package org.levelyn.avatar.domain.repository

import kotlinx.coroutines.reactor.awaitSingle
import kotlinx.coroutines.reactor.awaitSingleOrNull
import org.levelyn.avatar.domain.factory.StatFactory
import org.levelyn.avatar.domain.model.Stat
import org.levelyn.avatar.infra.entity.StatEntity
import org.levelyn.avatar.infra.repository.StatsR2dbcRepository
import org.springframework.stereotype.Repository

@Repository
class StatsRepositoryImpl(
    private val _statsRepo: StatsR2dbcRepository,
    private val _factory: StatFactory,
) : StatsRepository {
    override suspend fun save(stat: Stat) {
        _statsRepo.save(
            StatEntity(
                userId = stat.userId,
                level = stat.level,
                exp = stat.exp,
                atk = stat.atk,
                will = stat.will,
            )
        ).awaitSingle()
    }

    override suspend fun insert(userId: Long): Boolean {
        val isExists = _statsRepo.existsById(userId).awaitSingle()
        if (isExists) return false
        save(_factory.create(userId))
        return true
    }

    override suspend fun findByUserId(userId: Long): Stat? {
        return _statsRepo.findById(userId)
            .map {
                _factory.create(
                    userId = it.userId,
                    level = it.level,
                    exp = it.exp,
                    atk = it.atk,
                    will = it.will,
                )
            }
            .awaitSingleOrNull()
    }
}
