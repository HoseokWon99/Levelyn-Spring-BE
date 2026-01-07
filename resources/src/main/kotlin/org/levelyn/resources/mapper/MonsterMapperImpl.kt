package org.levelyn.resources.mapper

import org.levelyn.game.Regions
import org.levelyn.resources.domain.Monster
import org.springframework.stereotype.Component

@Component
class MonsterMapperImpl : MonsterMapper {
    override fun entityToMessage(monster: Monster): Regions.Monster {
        return Regions.Monster.newBuilder()
            .apply {
                id = monster.id
                name = monster.name
                hp = monster.hp
            }
            .build()
    }
}
