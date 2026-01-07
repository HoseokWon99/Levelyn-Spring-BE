package org.levelyn.common.event.stats

import org.levelyn.common.annotation.KafkaTopic
import org.levelyn.common.annotation.TargetAggregateId

@KafkaTopic("level-up")
data class UserLevelUpEvent(
    @TargetAggregateId
    val userId: Long,
    val level: Int,
    val atk: Float,
    val will: Float,
)
