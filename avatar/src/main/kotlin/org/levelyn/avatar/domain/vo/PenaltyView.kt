package org.levelyn.avatar.domain.vo

import org.levelyn.common.types.Percentage
import org.levelyn.common.types.UInteger

data class PenaltyView(
    val id: Long,
    val atkDebuff: Percentage,
    val willDebuff: Percentage,
    val count: UInteger,
)
