package com.facient.auth.utils.mapper;

import com.facient.auth.model.dto.UserDTO;
import com.facient.auth.model.dto.RoleDTO;
import com.facient.auth.model.entity.User;
import com.facient.auth.model.entity.Role;

public class AuthMapper {
    public static UserDTO toDTO(User user) {

        return new UserDTO(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getPhone(),
                user.getIsActive(),
                user.getIsVerified(),
                user.getLastLoginAt(),
                toDTO(user.getRole())
        );
    }


    private static RoleDTO toDTO(Role role) {

        return new RoleDTO(role.getId(),
                role.getName());
    }
}
