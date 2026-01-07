package org.levelyn.inventory.dto

data class UserItemDTO(
    val item: ItemDTO,
    val equipped: Boolean,
)
