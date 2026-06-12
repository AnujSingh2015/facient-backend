package com.facient.user.model.dto;

public record UserEducationDTO(Long id,
                               String degree,
                               String specialization,
                               String collegeName,
                               String universityName,
                               Integer startYear,
                               Integer endYear,
                               Double percentage) {
}
