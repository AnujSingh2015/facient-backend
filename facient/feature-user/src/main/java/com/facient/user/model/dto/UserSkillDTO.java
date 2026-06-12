package com.facient.user.model.dto;

import java.time.LocalDate;

public record UserSkillDTO(
        Long id,
        String skillName,
        String proficiencyLevel,
        Double yearsOfExperience,
        LocalDate lastUsedDate) {
}
