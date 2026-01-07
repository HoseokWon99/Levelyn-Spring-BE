package org.levelyn.avatar.domain.model

import org.levelyn.avatar.domain.vo.LevelUpPolicy
import org.levelyn.avatar.domain.vo.StatView
import org.levelyn.common.types.IdentifiableBase
import kotlin.math.floor

class Stat private constructor(
    val userId: Long,
    private val _policy: LevelUpPolicy,
) : IdentifiableBase() {
    var level: Int = 1
        private set
    var exp: Float = 0f
        private set
    var atk: Float = 0f
        private set
    var will: Float = 0f
        private set
    override val identifier: Long get() = userId

    constructor(
        userId: Long,
        level: Int,
        exp: Float,
        atk: Float,
        will: Float,
        policy: LevelUpPolicy,
    ) : this(userId, policy) {
        this.level = level
        this.exp = exp
        this.atk = atk
        this.will = will
    }

    fun gainExp(expIncrease: Float) : Boolean {
        val levelIncrease = floor(exp / _policy.expRequired).toInt()
        level += levelIncrease
        exp += expIncrease
        atk += _policy.atkIncrease * levelIncrease
        will += _policy.willIncrease * levelIncrease
        return levelIncrease > 0
    }

    fun toView(): StatView = StatView(level, exp, atk, will)
}
