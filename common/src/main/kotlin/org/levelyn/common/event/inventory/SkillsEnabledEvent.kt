package org.levelyn.common.event.inventory

import org.levelyn.common.annotation.KafkaTopic
import org.levelyn.common.annotation.TargetAggregateId

@KafkaTopic("skills-enabled")
data class SkillsEnabledEvent(
    @TargetAggregateId
    val userId: Long,
    val enabledSkills: List<EnabledSkill>,
) {
    data class EnabledSkill(val id: Long, val name: String)
}
