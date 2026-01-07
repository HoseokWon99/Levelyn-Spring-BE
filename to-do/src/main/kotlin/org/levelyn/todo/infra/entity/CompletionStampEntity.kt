package org.levelyn.todo.infra.entity

import org.levelyn.common.entity.EntityBase
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Embedded
import java.time.LocalDate

data class CompletionStampEntityId(
    @Column("repeat_id")
    val repeatId: Long,
    @Column
    val date: String = LocalDate.now().toString(),
)

class CompletionStampEntity(
    @Id
    @Embedded(onEmpty = Embedded.OnEmpty.USE_NULL)
    val id: CompletionStampEntityId?,
    isNew: Boolean,
) : EntityBase(isNew) {
    override val identifier: CompletionStampEntityId? get() = id
    val repeatId: Long? get() = id?.repeatId
    val date: String? get() = id?.date

    constructor(
        repeatId: Long,
        date: LocalDate,
        isNew: Boolean,
    ) : this(CompletionStampEntityId(repeatId, date.toString()), isNew)
}
