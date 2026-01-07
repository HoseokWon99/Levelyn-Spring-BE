package org.levelyn.todo.domain.model

import org.levelyn.common.aggregate.AggregateBase
import org.levelyn.common.identifier.TsidGenerator
import org.springframework.http.HttpStatus
import org.springframework.web.client.HttpClientErrorException
import java.time.LocalDate

class SingleToDo private constructor(
    val id: Long,
    val userId: Long,
    val repeatId: Long?,
    private var _date: LocalDate,
    private var _description: String,
    private var _completed: Boolean,
    isNew: Boolean,
) : AggregateBase(isNew) {
    override val identifier: Long get() = id
    val date: LocalDate get() = _date
    val description: String get() = _description
    val completed: Boolean get() = _completed

    constructor(
        id: Long,
        userId: Long,
        repeatId: Long?,
        date: LocalDate,
        description: String,
        completed: Boolean,
    ) : this(
        id = id,
        userId = userId,
        repeatId = repeatId,
        _date = date,
        _description = description,
        _completed = completed,
        isNew = false,
    )

    fun update(
        date: LocalDate? = null,
        description: String? = null,
    ) {
        if (repeatId != null)
            HttpClientErrorException(HttpStatus.CONFLICT, "Cannot update repeated to-do")

        if (isExpired())
            throw HttpClientErrorException(HttpStatus.CONFLICT, "Cannot update past or completed to-do")

        if (date != null) {
            _date = date.also {
                if (it < LocalDate.now())
                    throw HttpClientErrorException(HttpStatus.BAD_GATEWAY, "date cannot be in the past")
            }
        }

        description?.let { _description = it }
    }

    fun complete() {
        if (isExpired()) throw HttpClientErrorException(HttpStatus.CONFLICT, "Cannot complete past or already completed to-do")
        _completed = true
    }

    private fun isExpired(): Boolean = _date < LocalDate.now() || _completed

    companion object {
        fun create(
            userId: Long,
            repeatId: Long?,
            date: LocalDate,
            description: String,
        ) : SingleToDo = SingleToDo(
            id = TsidGenerator.generate(),
            userId = userId,
            repeatId = repeatId,
            _date = date,
            _description = description,
            _completed = false,
            isNew = true,
        )
    }
}
