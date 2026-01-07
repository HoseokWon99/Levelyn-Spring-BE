package org.levelyn.resources.domain

import org.levelyn.game.Items
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Table

@Table("items")
class Item(
    id: Long,
    name: String,
    description: String,
    @Column
    val type: Items.ItemType,
    @Column("attack_buff")
    val attackBuff: Float,
    @Column("effect_will_buff")
    val willBuff: Float,
    @Column("effect_item_probability_buff")
    val itemProbabilityBuff: Float,
    @Column("effect_coin_probability_buff")
    val coinProbabilityBuff: Float,
    @Column("effect_additional_exp")
    val additionalExp: Float,
    @Column("effect_additional_coin")
    val additionalCoin: Int,
    @Column("effect_penalty_discount")
    val penaltyDiscount: Int,
    @Column
    val weight: Float,
) : OwnableEntityBase(id, name, description)
