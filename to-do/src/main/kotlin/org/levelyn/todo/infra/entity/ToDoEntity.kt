package org.levelyn.todo.infra.entity

import org.levelyn.common.entity.MutableEntityBase
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Table

@Table("to-do-list")
class ToDoEntity(
    @Id
    val id: Long,
    @Column("user_id")
    val userId: Long,
    @Column("repeat_id")
    val repeatId: Long?,
    @Column
    var date: String,
    @Column("description")
    var description: String,
    @Column
    var completed: Boolean,
    isNew: Boolean = false,
) : MutableEntityBase(isNew) {
    override val identifier: Long get() = id
}
