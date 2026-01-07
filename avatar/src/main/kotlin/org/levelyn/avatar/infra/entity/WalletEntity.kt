package org.levelyn.avatar.infra.entity

import org.levelyn.common.entity.MutableEntityBase
import org.levelyn.common.types.UInteger
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Table

@Table("wallets")
class WalletEntity(
    @Id
    @Column("user_id")
    val userId: Long,
    @Column
    var balance: UInteger,
) : MutableEntityBase() {
    override val identifier: Long get() = userId
}
