package com.facient.user.model.dto;

import java.time.LocalDateTime;

public record UserDTO(Long id,
                      String username,
                      String email,
                      String phone,
                      Boolean isActive,
                      Boolean isVerified,
                      LocalDateTime lastLoginAt,
                      RoleDTO role) {
}
