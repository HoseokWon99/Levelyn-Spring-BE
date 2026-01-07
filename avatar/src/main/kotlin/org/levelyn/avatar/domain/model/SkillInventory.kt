package org.levelyn.avatar.domain.model

import org.levelyn.avatar.domain.vo.SkillView

class SkillInventory(
    val userId: Long,
    val capacity: Int,
) {
    private val _skills: MutableMap<Long, Skill> = HashMap()
    private val _slot: MutableSet<Skill> = HashSet()
    val skills: List<SkillView> get() = _skills.values.map(Skill::toView)
    val slot: List<SkillView> get() = _slot.map(Skill::toView)

    constructor(
        userId: Long,
        skills: Iterable<Pair<Long, Boolean>>,
        capacity: Int,
    ) : this(userId, capacity) {
        skills.forEach { (id, equipped) ->
            val skill = Skill(id, equipped, false)
            _skills[id] = skill
            if (equipped) _slot += skill
        }
    }

    fun addSkill(skillId: Long) {
        _skills.putIfAbsent(skillId, Skill(skillId))
    }

    fun updateSlot(skillId: Long) {
        val skill = _skills[skillId] ?: return

        if (_slot.contains(skill)) {
            _slot -= skill
            skill.equipped = false
        }
        else if (_slot.size < capacity) {
            _slot += skill.apply { equipped = true }
        }
    }
}
