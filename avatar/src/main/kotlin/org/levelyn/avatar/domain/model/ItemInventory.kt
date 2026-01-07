package org.levelyn.avatar.domain.model

import org.levelyn.avatar.domain.vo.ItemView

class ItemInventory private constructor(val userId: Long) {
    private val _items: MutableMap<Long, Item> = HashMap()
    private val _slot: MutableMap<String, Item> = HashMap()
    val items: List<ItemView> get() = _items.values.map(Item::toView)
    val slot: List<ItemView> get() = _slot.values.map(Item::toView)

    constructor(
        userId: Long,
        items: Iterable<Triple<Long, String, Boolean>>,
    ) : this(userId) {
       items.forEach { (id, type, equipped) ->
           val item = Item(id, type, equipped, false)
           _items[id] = item
           if (equipped) _slot[type] = item
       }
    }

    fun addItem(itemId: Long, itemType: String) {
        _items.putIfAbsent(itemId, Item(itemId, itemType))
    }

    fun updateSlot(itemId: Long) {
        val item = _items[itemId] ?: return

        if (_slot[item.type] == item) {
            _slot -= item.type
            item.equipped = false
        }
        else {
            _slot.put(item.type, item.apply { equipped = true })
                ?.apply { equipped = false }
        }
    }
}
