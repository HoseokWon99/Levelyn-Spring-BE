package org.levelyn.resources.domain

import org.levelyn.game.Skills
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Table

@Table("skills")
class Skill(
    id: Long,
    name: String,
    description: String,
    @Column("min_level_required")
    val minLevelRequired: Int,
    @Column("min_attack_required")
    val minAttackRequired: Float,
    @Column("min_will_required")
    val minWillRequired: Float,
    @Column("condition_subject")
    val conditionSubject: Skills.SkillCondition.Subject,
    @Column("condition_predicate")
    val conditionPredicate: Skills.SkillCondition.Predicate,
    @Column("condition_value")
    val conditionValue: Float,
    @Column("attack_frac_damage")
    val attackFracDamage: Float,
    @Column("mob_hp_frac_damage")
    val mobHpFracDamage: Float,
) : OwnableEntityBase(id, name, description)
