package org.levelyn.resources.repository

import org.levelyn.resources.domain.Region
import org.springframework.data.repository.kotlin.CoroutineCrudRepository

interface RegionsRepository : CoroutineCrudRepository<Region, Long>
