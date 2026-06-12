package com.facient.common.util;

import org.springframework.security.core.Authentication;

public class SecurityUtils {

    public static String getCurrentUsername(Authentication authentication) {
        return authentication.getName();
    }
}
