package com.facient.common.exception;

import com.facient.common.response.ErrorResponse;
import com.facient.common.constants.*;
import io.jsonwebtoken.ExpiredJwtException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<?> handleExpiredJwt(ExpiredJwtException ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of(AppConstants.STATUS, HttpStatus.UNAUTHORIZED.value(),
                        AppConstants.MESSAGE, AppConstants.JWT_TOKEN_EXPIRED
                ));
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleUserNotFound(UserNotFoundException ex) {
        ErrorResponse error = new ErrorResponse(HttpStatus.NOT_FOUND.value(),ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        ErrorResponse error = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                AppConstants.SOMETHING_WENT_WRONG
        );
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public static class UserNotFoundException extends RuntimeException {
        public UserNotFoundException(String username) {

            super(AppConstants.USER_NOT_FOUND + username);
        }
    }

    public static class AccessDeniedException extends RuntimeException {
        public AccessDeniedException(String errorMsg) {

            super(errorMsg);
        }
    }
}
