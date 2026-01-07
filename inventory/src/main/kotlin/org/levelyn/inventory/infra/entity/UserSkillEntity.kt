package org.levelyn.inventory.infra.entity

import org.levelyn.common.entity.MutableEntityBase
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Embedded
import org.springframework.data.relational.core.mapping.Table

data class UserSkillEntityId(
    @Column("user_id")
    val userId: Long,
    @Column("skill_id")
    val skillId: Long,
)

@Table("user_skills")
class UserSkillEntity(
    @Id
    @Embedded(onEmpty = Embedded.OnEmpty.USE_NULL)
    val id: UserSkillEntityId?,
    @Column
    var equipped: Boolean,
    isNew: Boolean,
) : MutableEntityBase(isNew) {
    val userId: Long? get() = id?.userId
    val skillId: Long? get() = id?.skillId
    override val identifier: UserSkillEntityId? get() = id

    constructor(
        userId: Long,
        skillId: Long,
        equipped: Boolean = false,
        isNew: Boolean = false,
    ) : this(
        id = UserSkillEntityId(userId, skillId),
        equipped = equipped,
        isNew = isNew,
    )
}
