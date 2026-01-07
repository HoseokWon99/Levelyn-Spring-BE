package org.levelyn.resources.service

import org.levelyn.game.Regions

interface RegionsService {
    suspend fun getRegion(currentPosition: Long): Regions.Region
}
