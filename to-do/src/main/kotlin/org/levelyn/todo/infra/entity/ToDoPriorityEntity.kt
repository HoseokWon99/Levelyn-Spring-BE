package org.levelyn.todo.infra.entity

import org.levelyn.common.entity.MutableEntityBase
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Embedded
import org.springframework.data.relational.core.mapping.Table

data class ToDoPriorityEntityId(
    @Column("to_do_id")
    val toDoId: Long,
    @Column
    val date: String,
)

@Table("to-do-priorities")
class ToDoPriorityEntity(
    @Id
    @Embedded(onEmpty = Embedded.OnEmpty.USE_NULL)
    val id: ToDoPriorityEntityId?,
    @Column
    var priority: Int,
) : MutableEntityBase(false) {
    val toDoId: Long? get() = id?.toDoId
    val date: String? get() = id?.date
    override val identifier: ToDoPriorityEntityId? get() = id
}
