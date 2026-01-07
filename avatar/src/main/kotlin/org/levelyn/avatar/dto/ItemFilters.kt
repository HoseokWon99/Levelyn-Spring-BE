package org.levelyn.avatar.dto

data class ItemFilters(
    val itemIds: List<Long> = emptyList(),
    val orEquipped: Boolean? = null,
)
