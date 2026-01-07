package org.levelyn.inventory.domain.command

import org.axonframework.modelling.command.TargetAggregateIdentifier

data class UpdateUserStatExpCommand(
    @TargetAggregateIdentifier
    val userId: Long,
    val expIncrease: Float,
) {
    init { require(expIncrease >= 0) { "expIncrease must be non-negative" } }
}
