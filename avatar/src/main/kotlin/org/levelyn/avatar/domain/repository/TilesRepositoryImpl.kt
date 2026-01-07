package org.levelyn.avatar.domain.repository

import kotlinx.coroutines.reactive.asFlow
import kotlinx.coroutines.reactor.awaitSingle
import kotlinx.coroutines.reactor.awaitSingleOrNull
import org.levelyn.avatar.domain.model.Penalty
import org.levelyn.avatar.domain.model.Tile
import org.levelyn.avatar.infra.entity.PenaltyEntity
import org.levelyn.avatar.infra.entity.TileEntity
import org.levelyn.avatar.infra.repository.PenaltiesR2dbcRepository
import org.levelyn.avatar.infra.repository.TilesR2dbcRepository
import org.springframework.stereotype.Repository
import org.springframework.transaction.annotation.Transactional

@Repository
class TilesRepositoryImpl(
    private val _tilesRepo: TilesR2dbcRepository,
    private val _penaltiesRepo: PenaltiesR2dbcRepository,
) : TilesRepository {
    @Transactional
    override suspend fun save(tile: Tile) {
        _tilesRepo.save(TileEntity(tile.userId, tile.position)).awaitSingle()

        _penaltiesRepo.saveAll(
            tile.penalties.map {
                PenaltyEntity(
                    it.id,
                    tile.userId,
                    it.atkDebuff,
                    it.willDebuff,
                    it.count,
                )
            }
        ).asFlow().collect {}
    }

    override suspend fun findByUserId(userId: Long): Tile? {
        val position = _tilesRepo.findById(userId)
            .map { it.position }
            .awaitSingleOrNull() ?: return null

        val penalties = _penaltiesRepo.findAllByUserId(userId)
            .filter { !it.count.isZero() }
            .map { Penalty(it.id, it.atkDebuff, it.willDebuff, it.count) }
            .collectList()
            .awaitSingle()

        return Tile(userId, position, penalties)
    }
}
