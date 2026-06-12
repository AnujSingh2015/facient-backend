package com.facient.user.model.dto;

import java.time.LocalDate;

public record UserPersonalDetailsDTO(String fullName,
                                     LocalDate dob,
                                     String gender,
                                     String maritalStatus,
                                     String nationality,
                                     String bio,
                                     String about,
                                     String profileImage,
                                     String coverImage) {
}
