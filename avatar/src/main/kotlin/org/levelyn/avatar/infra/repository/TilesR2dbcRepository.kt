package org.levelyn.avatar.infra.repository

import org.levelyn.avatar.infra.entity.TileEntity
import org.springframework.data.repository.reactive.ReactiveCrudRepository

interface TilesR2dbcRepository : ReactiveCrudRepository<TileEntity, Long>
