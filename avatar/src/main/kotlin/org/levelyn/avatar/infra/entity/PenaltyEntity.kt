package org.levelyn.avatar.infra.entity

import org.levelyn.common.entity.MutableEntityBase
import org.levelyn.common.types.Percentage
import org.levelyn.common.types.UInteger
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Table

@Table("penalties")
class PenaltyEntity(
    @Id
    val id: Long,
    @Column("user_id")
    val userId: Long,
    @Column("atk_debuff")
    val atkDebuff: Percentage,
    @Column("will_debuff")
    val willDebuff: Percentage,
    @Column
    var count: UInteger,
) : MutableEntityBase() {
    override val identifier: Long get() = userId
}
