package org.levelyn.resources.mapper

import org.levelyn.game.Items
import org.levelyn.resources.domain.Item
import org.springframework.stereotype.Component

@Component
class ItemMapperImpl : ItemMapper {
    override fun entityToMessage(
        item: Item,
        withEffect: Boolean
    ): Items.Item {
        return Items.Item.newBuilder()
            .apply {
                id = item.id
                name = item.name
                description = item.description

                if (withEffect) {
                    effect = Items.ItemEffect.newBuilder()
                        .apply {
                            attackBuff = item.attackBuff
                            willBuff = item.willBuff
                            itemProbabilityBuff = item.itemProbabilityBuff
                            coinProbabilityBuff = item.coinProbabilityBuff
                            additionalExp = item.additionalExp
                            additionalCoin = item.additionalCoin
                            penaltyDiscount = item.penaltyDiscount
                        }
                        .build()
                }
            }
            .build()
    }
}
