package org.levelyn.resources.repository

import org.levelyn.resources.domain.Item
import org.springframework.data.repository.kotlin.CoroutineCrudRepository

interface ItemsRepository : CoroutineCrudRepository<Item, Long>
