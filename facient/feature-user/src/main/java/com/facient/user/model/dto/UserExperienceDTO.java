package com.facient.user.model.dto;

import java.time.LocalDate;

public record UserExperienceDTO(Long id,
                                String companyName,
                                String designation,
                                String employmentType,
                                LocalDate startDate,
                                LocalDate endDate,
                                Boolean currentlyWorking,
                                String description) {
}
