package org.levelyn.avatar.domain.repository

import org.levelyn.avatar.domain.model.Tile

interface TilesRepository {
    suspend fun save(tile: Tile)
    suspend fun findByUserId(userId: Long): Tile?
}
