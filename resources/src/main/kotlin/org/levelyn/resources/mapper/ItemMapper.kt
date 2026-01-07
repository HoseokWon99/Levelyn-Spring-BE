package org.levelyn.resources.mapper

import org.levelyn.game.Items
import org.levelyn.resources.domain.Item

interface ItemMapper {
    fun entityToMessage(item: Item, withEffect: Boolean = false): Items.Item
}
