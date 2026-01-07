package org.levelyn.inventory.infra.entity

import org.levelyn.common.entity.MutableEntityBase
import org.springframework.data.annotation.Id
import org.springframework.data.domain.Persistable
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Embedded
import org.springframework.data.relational.core.mapping.Table

data class UserItemEntityId(
    @Column("user_id")
    val userId: Long,
    @Column("item_id")
    val itemId: Long,
)

@Table("user_items")
class UserItemEntity(
    @Id
    @Embedded(onEmpty = Embedded.OnEmpty.USE_NULL)
    val id: UserItemEntityId?,
    @Column("item_type")
    val itemType: String,
    @Column
    var equipped: Boolean,
    isNew: Boolean,
) : MutableEntityBase(isNew) {
    val userId: Long? get() = id?.userId
    val itemId: Long? get() = id?.itemId
    override val identifier: UserItemEntityId? get() = id

    constructor(
        userId: Long,
        itemId: Long,
        itemType: String,
        equipped: Boolean = false,
        isNew: Boolean,
    ) : this(
        id = UserItemEntityId(userId, itemId),
        itemType = itemType,
        equipped = equipped,
        isNew = isNew,
    )
}
