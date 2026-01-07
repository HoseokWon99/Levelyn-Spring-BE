package org.levelyn.avatar.service

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import org.levelyn.avatar.dto.ItemDTO
import org.levelyn.game.Items
import org.levelyn.game.ItemsServiceGrpc
import org.springframework.stereotype.Service

@Service
class ItemsClientServiceImpl(
    private val _itemsStub: ItemsServiceGrpc.ItemsServiceBlockingStub,
) : ItemsClientService {
    override suspend fun fetchItems(
        itemIds: List<Long>,
        fetchEffect: Boolean,
    ): List<ItemDTO> {
        val reqMsg = Items.GetItemsByIdsRequest.newBuilder()
            .apply {
                addAllIds(itemIds)
                withEffect = fetchEffect
            }
            .build()

        return CoroutineScope(Dispatchers.IO)
            .async { _itemsStub.getAllByIds(reqMsg).itemsList.map { it.toDTO() } }
            .await()
    }

    private companion object {
        fun Items.Item.toDTO(): ItemDTO {
            return ItemDTO(
                id = id,
                type = type.name,
                name = name,
                description = description,
            )
        }
    }
}
