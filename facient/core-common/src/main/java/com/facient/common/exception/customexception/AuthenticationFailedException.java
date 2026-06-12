package com.facient.common.exception.customexception;

public class AuthenticationFailedException extends RuntimeException {

    public AuthenticationFailedException(String message) {

        super(message);
    }
}
