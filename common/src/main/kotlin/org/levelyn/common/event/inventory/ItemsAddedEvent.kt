package org.levelyn.common.event.inventory

import org.levelyn.common.annotation.KafkaTopic
import org.levelyn.common.annotation.TargetAggregateId

@KafkaTopic("items-added")
data class ItemsAddedEvent(
    @TargetAggregateId
    val userId: Long,
    val addedItems: List<AddedItem>,
) {
    data class AddedItem(val id: Long, val name: String)
}
