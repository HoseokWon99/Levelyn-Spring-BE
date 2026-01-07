package org.levelyn.avatar.infra.entity

import org.levelyn.common.entity.MutableEntityBase
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Table

@Table("stats")
class StatEntity(
    @Id
    @Column("user_id")
    val userId: Long,
    @Column
    var level: Int,
    @Column
    var exp: Float,
    @Column
    var atk: Float,
    @Column
    var will: Float,
) : MutableEntityBase() {
    override val identifier: Long get() = userId
}
