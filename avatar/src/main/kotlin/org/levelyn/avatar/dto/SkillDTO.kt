package org.levelyn.avatar.dto

data class SkillDTO(
    val id: Long,
    val name: String,
    val description: String,
    val requirement: SkillRequirementDTO,
)
