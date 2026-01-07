package org.levelyn.inventory.consumer

import org.levelyn.common.event.stats.UserLevelUpEvent
import org.levelyn.common.kafka.KafkaEventListener
import org.levelyn.inventory.service.UserSkillsService
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Component

@Component
class UserLevelUpEventListener(
    private val _userSkillsService: UserSkillsService,
) : KafkaEventListener<UserLevelUpEvent> {
    @KafkaListener(topics = ["level-up"])
    override suspend fun listen(msg: UserLevelUpEvent) {
        val (userId, level, atk, will) = msg
        _userSkillsService.runCatching { enableSkills(userId, level, atk, will) }
    }
}
