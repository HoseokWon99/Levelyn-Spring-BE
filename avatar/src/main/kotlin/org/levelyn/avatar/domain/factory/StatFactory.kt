package org.levelyn.avatar.domain.factory

import org.levelyn.avatar.domain.model.Stat

interface StatFactory {
    fun create(
        userId: Long,
        level: Int,
        exp: Float,
        atk: Float,
        will: Float,
    ) : Stat

    fun create(userId: Long) : Stat
}
