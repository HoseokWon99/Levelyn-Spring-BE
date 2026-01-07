package org.levelyn.resources.mapper

import org.levelyn.game.Regions
import org.levelyn.resources.domain.Region
import org.springframework.stereotype.Component

@Component
class RegionMapperImpl : RegionMapper {
    override fun entityToMessage(region: Region): Regions.Region {
        return Regions.Region.newBuilder()
            .apply {
                id = region.id
                name = region.name
            }
            .build()
    }
}
