package org.levelyn.resources.domain

import org.levelyn.common.entity.MutableEntityBase
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Table

@Table("monsters")
class Monster(
    @Id
    val id: Long,
    @Column("region_id")
    val regionId: Long,
    @Column
    val name: String,
    @Column
    val hp: Float,
) : MutableEntityBase() {
    override val identifier: Long get() = id
}
