package org.levelyn.inventory.dto

data class ItemFilters(
    val itemIds: List<Long> = emptyList(),
    val orEquipped: Boolean? = null,
)
