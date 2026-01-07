package org.levelyn.todo.infra.entity

import org.levelyn.common.entity.MutableEntityBase
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Table
import java.time.temporal.ChronoUnit

@Table("repeat_rule")
class RepeatRuleEntity(
    @Id
    val id: Long,
    @Column("user_id")
    val userId: Long,
    @Column
    var since: String,
    @Column
    var until: String?,
    @Column
    var amount: Long,
    @Column
    var unit: ChronoUnit,
    @Column
    var description: String,
    isNew: Boolean,
) : MutableEntityBase(isNew) {
    override val identifier: Long get() = id
}
