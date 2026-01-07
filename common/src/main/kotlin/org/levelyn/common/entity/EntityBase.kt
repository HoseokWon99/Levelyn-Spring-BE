package org.levelyn.common.entity

import org.springframework.data.annotation.CreatedDate
import org.springframework.data.relational.core.mapping.Column
import org.levelyn.common.types.IdentifiableBase
import org.springframework.data.domain.Persistable
import java.time.Instant

abstract class EntityBase(
    private val _isNew: Boolean,
): IdentifiableBase(), Persistable<Any> {
    override fun getId(): Any? = if (_isNew) null else identifier
    override fun isNew(): Boolean = _isNew

    @CreatedDate
    @Column("created_at")
    open var createdAt: Instant? = null
        protected set
}
