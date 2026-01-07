package org.levelyn.common.entity

import org.springframework.data.annotation.LastModifiedDate
import org.springframework.data.relational.core.mapping.Column
import java.time.Instant

abstract class MutableEntityBase(isNew: Boolean) : EntityBase(isNew) {
    @LastModifiedDate
    @Column("updated_at")
    open var updatedAt: Instant? = null
        protected set
}
