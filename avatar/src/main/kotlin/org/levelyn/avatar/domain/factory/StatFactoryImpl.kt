package org.levelyn.avatar.domain.factory

import org.levelyn.avatar.domain.model.Stat
import org.levelyn.avatar.domain.vo.LevelUpPolicy
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component

@Component
class StatFactoryImpl(
    @param:Value($$"${app.stats.level-up.exp-required}")
    private val _expRequired: Float,
    @param:Value($$"${app.stats.level-up.atk-increase}")
    private val _atkIncrease: Float,
    @param:Value($$"${app.stats.level-up.will-increase}")
    private val _willIncrease: Float,
    @param:Value($$"${app.stats.initial-atk}")
    private val _initialAtk: Float,
    @param:Value($$"${app.stats.initial-will}")
    private val _initialWill: Float,
) : StatFactory {
    private final val _policy = LevelUpPolicy(_expRequired, _atkIncrease, _willIncrease)

    override fun create(
        userId: Long,
        level: Int,
        exp: Float,
        atk: Float,
        will: Float
    ): Stat {
        return Stat(userId, level, exp, atk, will, _policy)
    }

    override fun create(userId: Long): Stat {
        return create(userId, 1, 0f, _initialAtk, _initialWill)
    }
}
