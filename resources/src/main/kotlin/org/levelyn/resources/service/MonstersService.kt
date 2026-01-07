package org.levelyn.resources.service

import org.levelyn.game.Regions

interface MonstersService {
    suspend fun pickMonster(regionId: Long): Regions.Monster
}
