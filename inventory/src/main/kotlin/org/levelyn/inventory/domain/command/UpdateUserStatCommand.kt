package org.levelyn.inventory.domain.command

import org.axonframework.modelling.command.TargetAggregateIdentifier

data class UpdateUserStatCommand(
    @TargetAggregateIdentifier
    val userId: Long,
    val nextLevel: Int,
    val atkIncrease: Float,
    val willIncrease: Float,
)
