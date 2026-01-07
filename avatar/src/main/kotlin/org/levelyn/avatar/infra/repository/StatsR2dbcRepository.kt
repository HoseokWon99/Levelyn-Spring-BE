package org.levelyn.avatar.infra.repository

import org.levelyn.avatar.infra.entity.StatEntity
import org.springframework.data.repository.reactive.ReactiveCrudRepository

interface StatsR2dbcRepository : ReactiveCrudRepository<StatEntity, Long>
