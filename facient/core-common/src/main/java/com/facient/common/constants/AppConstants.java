package com.facient.common.constants;

public final class AppConstants {

    public static final String ANSWER = "answer";

    private AppConstants() {
        // Prevent instantiation
    }

    // =========================
    // SUCCESS MESSAGES
    // =========================
    public static final String LOGIN_SUCCESS =
            "Login successful";

    public static final String USER_REGISTERED_SUCCESS =
            "User registered successfully!";

    public static final String PASSWORD_RESET_SUCCESS =
            "Password reset successfully";

    public static final String SECURITY_ANSWER_VALID =
            "Security answer validated successfully";

    public static final String USERNAME_DOES_NOT_EXISTS =
            "Username does not exists";

    // =========================
    // ERROR MESSAGES
    // =========================
    public static final String INVALID_USERNAME_PASSWORD =
            "Invalid username or password";

    public static final String USER_NOT_FOUND =
            "User not found for User Name=";

    public static final String ROLE_NOT_FOUND =
            "Role not found for role name: ";

    public static final String INVALID_REFRESH_TOKEN =
            "Invalid refresh token";

    public static final String REFRESH_TOKEN_EXPIRED =
            "Refresh token expired";

    public static final String INVALID_JWT_TOKEN =
            "Invalid JWT token";
    public static final String INVALID_ANSWER =
            "Invalid answer";

    // =========================
    // JWT
    // =========================
    public static final String TOKEN_PREFIX =
            "Bearer ";

    public static final String AUTHORIZATION =
            "Authorization";

    public static final String REFRESH =
            "refresh";

    public static final String USER_ID = "userId";

    public static final String ROLE_NAME =
            "role";

    public static final String ROLE_ID =
            "roleId";

    public static final String USER_NAME =
            "username";

    public static final String FACIENT_API =
            "facient-api";

    public static final String TYPE =
            "type";

    public static final String ISSUED_AT =
            "issuedAt";

    public static final String ISSUED_BY =
            "issuedBy";

    public static final String STATUS =
            "status";

    public static final String MESSAGE =
            "message";

    public static final String ACCESS_TOKEN =
            "accessToken";

    public static final String REFRESH_TOKEN =
            "refreshToken";

    // =========================
    // LOGGING
    // =========================
    public static final String LOGIN_INITIATED =
            "Login initiated for user: {}";

    public static final String LOGIN_SUCCESS_LOG =
            "Login success for user: {}";

    public static final String SIGNUP_LOG =
            "Signup initiated for user: {}";

    public static final String RESET_PASSWORD_LOG =
            "Resetting password for user: {}";

    public static final String SOMETHING_WENT_WRONG =
            "Something went wrong";

    public static final String JWT_TOKEN_EXPIRED =
            "JWT token has expired. Please login again.";

    public static final String VERIFYING_SECURITY_ANSWER =
            "Verifying security answer for username={}";


    //===========
    //TRACING ID
    //===========

    public static final String X_TRACE_ID =
            "X-Trace-Id";

    public static final String TRACE_ID =
            "traceId";

    public static final String SECURITY_QUESTION =
            "question";

}
