package org.levelyn.resources.domain

import org.levelyn.common.entity.MutableEntityBase
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Table

@Table("regions")
class Region(
    @Id
    val id: Long,
    @Column
    val name: String,
) : MutableEntityBase() {
    override val identifier: Long get() = id
}
