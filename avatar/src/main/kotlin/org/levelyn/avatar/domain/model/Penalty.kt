package org.levelyn.avatar.domain.model

import org.levelyn.avatar.domain.vo.PenaltyView
import org.levelyn.common.identifier.TsidGenerator
import org.levelyn.common.types.IdentifiableBase
import org.levelyn.common.types.Percentage
import org.levelyn.common.types.UInteger

class Penalty private constructor(
    val id: Long,
    val atkDebuff: Percentage,
    val willDebuff: Percentage,
) : IdentifiableBase() {
    var count: UInteger = UInteger.ZERO
        private set

    override val identifier: Long get() = id

    constructor(
        id: Long,
        atkDebuff: Percentage,
        willDebuff: Percentage,
        count: UInteger,
    ) : this(id, atkDebuff, willDebuff) {
        this.count = count
    }

    fun decreaseCount() { count-- }
    fun toView(): PenaltyView = PenaltyView(id, atkDebuff, willDebuff, count)

    companion object {
        fun create(
            atkDebuff: Percentage,
            willDebuff: Percentage,
            count: UInteger,
        ) : Penalty = Penalty(
            id = TsidGenerator.generate(),
            atkDebuff = atkDebuff,
            willDebuff = willDebuff,
            count = count,
        )
    }
}
