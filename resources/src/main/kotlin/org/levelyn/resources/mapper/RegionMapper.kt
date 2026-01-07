package org.levelyn.resources.mapper

import org.levelyn.game.Regions
import org.levelyn.resources.domain.Region

interface RegionMapper {
    fun entityToMessage(region: Region): Regions.Region
}
