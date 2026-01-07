package org.levelyn.inventory.domain.vo

data class ItemView(
    val id: Long,
    val type: String,
    val equipped: Boolean,
    val isNewOrUpdated: Boolean,
)
