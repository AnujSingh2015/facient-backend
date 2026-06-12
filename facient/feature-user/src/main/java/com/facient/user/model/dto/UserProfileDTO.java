package com.facient.user.model.dto;

import java.util.List;

public record UserProfileDTO(UserDTO user,
                             UserPersonalDetailsDTO personalDetails,
                             List<UserEducationDTO> education,
                             List<UserExperienceDTO> experience,
                             List<UserAddressDTO> addresses,
                             List<UserSkillDTO> skills,
                             List<UserMediaDTO> media) {
}
