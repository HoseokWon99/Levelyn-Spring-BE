package org.levelyn.todo.domain.vo

import java.time.LocalDate

class RepeatPeriod private constructor(
    val since: LocalDate,
    val until: LocalDate? = null,
) {
    init { require(until == null || until > since) }
    operator fun component1() = since
    operator fun component2() = until

    fun contains(day: LocalDate): Boolean =
        day >= since && (until == null || day <= until)

    companion object {
        fun of(
            since: LocalDate,
            until: LocalDate? = null
        ) : RepeatPeriod {
            if (until == null || until > since) return RepeatPeriod(since, until)
            return RepeatPeriod(until, since)
        }
    }
}
