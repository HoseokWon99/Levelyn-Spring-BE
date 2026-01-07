package org.levelyn.todo.domain.model

import org.levelyn.common.aggregate.AggregateBase
import org.levelyn.common.identifier.TsidGenerator
import org.levelyn.todo.domain.vo.RepeatPeriod
import org.springframework.http.HttpStatus
import org.springframework.web.client.HttpClientErrorException
import java.time.LocalDate
import java.time.temporal.ChronoUnit

class RepeatedToDo private constructor(
    val id: Long,
    val userId: Long,
    private var _period: RepeatPeriod,
    private var _amount: Long,
    private var _unit: ChronoUnit,
    private var _description: String,
    private var _dailyStamp: CompletionStamp?,
    isNew: Boolean,
) : AggregateBase(isNew) {
    override val identifier: Long get() = id
    val period: RepeatPeriod get() = _period
    val amount: Long get() = _amount
    val unit: ChronoUnit get() = _unit
    val description: String get() = _description
    val dailyStamp: CompletionStamp? get() = _dailyStamp

    constructor(
        id: Long,
        userId: Long,
        period: RepeatPeriod,
        amount: Long,
        unit: ChronoUnit,
        description: String,
        dailyStamp: CompletionStamp?,
    ) : this(
        id = id,
        userId = userId,
        _period = period,
        _amount = amount,
        _unit = unit,
        _description = description,
        _dailyStamp = dailyStamp,
        isNew = false,
    )

    fun update(
        period: RepeatPeriod? = null,
        amount: Long? = null,
        unit: ChronoUnit? = null,
        description: String? = null,
    ) {
        period?.let { _period = it; updated = true }
        amount?.let { _amount = it; updated = true }
        unit?.let { _unit = it; updated = true }
        description?.let { _description = it; updated = true }
    }

    fun complete() {
        if (_dailyStamp != null) return

        val today = LocalDate.now().also {
            if (!isDayToDo(it))
                throw HttpClientErrorException(HttpStatus.CONFLICT, "today is not in the repeat period")
        }

        _dailyStamp = CompletionStamp(id, today)
        updated = true
    }

    private fun isDayToDo(today: LocalDate): Boolean =
        period.contains(today) && period.since.until(today, unit) % amount == 0L

    companion object {
        fun create(
            userId: Long,
            period: RepeatPeriod,
            amount: Long,
            unit: ChronoUnit,
            description: String,
        ) : RepeatedToDo = RepeatedToDo(
            id = TsidGenerator.generate(),
            userId = userId,
            _period = period,
            _amount = amount,
            _unit = unit,
            _description = description,
            _dailyStamp = null,
            isNew = true,
        )
    }
}
