package com.facient.common.exception.customexception;

import com.facient.common.constants.AppConstants;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String msg) {
        super(AppConstants.USER_NOT_FOUND + msg);
    }
}
