package org.levelyn.todo.domain.model

import org.levelyn.common.aggregate.AggregateBase
import java.time.LocalDate

class CompletionStamp private constructor(
    val repeatId: Long,
    val date: LocalDate,
    isNew: Boolean,
) : AggregateBase(isNew) {
    override val identifier = repeatId to date

    constructor(
        repeatId: Long,
        date: LocalDate,
    ) : this(repeatId, date, false)

    companion object {
        fun create(
            repeatId: Long,
            date: LocalDate,
        ) = CompletionStamp(
            repeatId = repeatId,
            date = date,
            isNew = true,
        )
    }
}
