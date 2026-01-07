package org.levelyn.inventory.domain.command

import org.axonframework.modelling.command.TargetAggregateIdentifier

data class CreateUserStatCommand(
    @TargetAggregateIdentifier
    val userId: Long,
    val initialAtk: Float,
    val initialWill: Float,
)
