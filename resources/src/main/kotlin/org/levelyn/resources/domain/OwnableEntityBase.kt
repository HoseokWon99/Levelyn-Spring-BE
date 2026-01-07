package org.levelyn.resources.domain

import org.levelyn.common.entity.MutableEntityBase
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Column

abstract class OwnableEntityBase(
    @Id
    val id: Long,
    @Column
    val name: String,
    @Column
    val description: String,
) : MutableEntityBase() {
    override val identifier: Long get() = id
}
