package org.levelyn.avatar.infra.repository

import org.levelyn.avatar.infra.entity.WalletEntity
import org.springframework.data.repository.reactive.ReactiveCrudRepository

interface WalletsR2dbcRepository : ReactiveCrudRepository<WalletEntity, Long>
