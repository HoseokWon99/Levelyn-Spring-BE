package org.levelyn.avatar.domain.model

import org.levelyn.avatar.domain.vo.PenaltyView
import org.levelyn.common.types.IdentifiableBase
import org.levelyn.common.types.Percentage
import org.levelyn.common.types.UInteger

class Tile private constructor(
    val userId: Long,
    private val _penalties: MutableList<Penalty>,
) : IdentifiableBase() {
    var position: UInteger = UInteger.ZERO
        private set
    val penalties: List<PenaltyView> get() = _penalties.map(Penalty::toView)
    override val identifier: Long get() = userId

    constructor(
        userId: Long,
        position: UInteger,
        penalties: Collection<Penalty>,
    ) : this(
        userId = userId,
        _penalties = ArrayList<Penalty>((penalties.size * 1.5).toInt())
            .apply { addAll(penalties) },
    ) { this.position = position }

    fun advance() {
        ++position
        _penalties.forEach(Penalty::decreaseCount)
    }

    fun addPenalty(
        atkDebuff: Percentage,
        willDebuff: Percentage,
        count: UInteger,
    ) {
        if (count.isZero()) return
        _penalties += Penalty.create(atkDebuff, willDebuff, count)
    }

    companion object {
        fun create(userId: Long): Tile = Tile(
            userId = userId,
            position = UInteger.ZERO,
            penalties = emptyList(),
        )
    }
}
