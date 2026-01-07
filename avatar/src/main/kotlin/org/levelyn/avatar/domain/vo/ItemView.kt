package org.levelyn.avatar.domain.vo

data class ItemView(
    val id: Long,
    val type: String,
    val equipped: Boolean,
    val isNewOrUpdated: Boolean,
)
