package org.levelyn.resources.repository

import kotlinx.coroutines.reactive.awaitFirstOrNull
import kotlinx.coroutines.reactive.collect
import org.levelyn.resources.domain.RandomItem
import org.springframework.data.domain.Range
import org.springframework.data.redis.core.ReactiveRedisTemplate
import org.springframework.data.redis.core.ZSetOperations
import org.springframework.stereotype.Repository

@Repository
class RandomItemsRepositoryImpl(
    private val _redis: ReactiveRedisTemplate<String, Long>
) : RandomItemsRepository {
    override suspend fun saveAll(items: List<RandomItem>) {
        val tuples = ArrayList<ZSetOperations.TypedTuple<Long>>(items.size)

        items.forEach { (itemId, score) ->
            tuples += ZSetOperations.TypedTuple.of(itemId, score)
        }

        _redis.opsForZSet().addAll(KEY, tuples).collect {}
    }

    override suspend fun findItemIdByScoreBetween(
        minScore: Double,
        maxScore: Double,
    ): Long? {
        return _redis.opsForZSet()
            .rangeByScore(KEY, Range.rightOpen(minScore, maxScore))
            .awaitFirstOrNull()
    }

    private companion object {
        const val KEY = "random-items"
    }
}
