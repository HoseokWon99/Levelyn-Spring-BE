package org.levelyn.resources.mapper

import org.levelyn.game.Skills
import org.levelyn.resources.domain.Skill
import org.springframework.stereotype.Component

@Component
class SkillMapperImpl : SkillMapper {
    override fun entityToMessage(
        skill: Skill,
        withEffect: Boolean
    ): Skills.Skill {
        return Skills.Skill.newBuilder()
            .apply {
                id = skill.id
                name = skill.name
                description = skill.description

                requirement = Skills.SkillRequirement.newBuilder()
                    .apply {
                        minLevel = skill.minLevelRequired
                        minAttack = skill.minAttackRequired
                        minWill = skill.minWillRequired
                    }
                    .build()

                if (withEffect) {
                    effect = Skills.SkillEffect.newBuilder()
                        .apply {
                            condition = Skills.SkillCondition.newBuilder()
                                .apply {
                                    subject = skill.conditionSubject
                                    predicate = skill.conditionPredicate
                                    value = skill.conditionValue
                                }
                                .build()

                            damage = Skills.SkillDamage.newBuilder()
                                .apply {
                                    attackFrac = skill.attackFracDamage
                                    mobHpFrac = skill.mobHpFracDamage
                                }
                                .build()
                        }
                        .build()
                }
            }
            .build()
    }
}
