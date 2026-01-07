package org.levelyn.inventory.dto

data class SkillFilters(
    val skillIds: List<Long> = emptyList(),
    val orEquipped: Boolean? = null,
)
