package com.facient.common.exception.customexception;


public class UsernameAlreadyExistsException extends RuntimeException {

    public UsernameAlreadyExistsException(String username) {

        super("Username '" + username + "' already exists.");
    }
}

