package org.levelyn.resources.mapper

import org.levelyn.game.Regions
import org.levelyn.resources.domain.Monster

interface MonsterMapper {
    fun entityToMessage(monster: Monster): Regions.Monster
}
