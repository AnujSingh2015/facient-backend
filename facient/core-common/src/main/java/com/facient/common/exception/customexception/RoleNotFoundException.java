package com.facient.common.exception.customexception;

public class RoleNotFoundException extends RuntimeException {

    public RoleNotFoundException(String roleName) {
        super("Role not found for role name: " + roleName);
    }
}

