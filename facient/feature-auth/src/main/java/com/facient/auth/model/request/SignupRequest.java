package com.facient.auth.model.request;

import lombok.Data;

@Data
public class SignupRequest {
    private String username;
    private String password;
    private String role;
    private String email;
    private String phone;
    private String securityQuestion;
    private String securityAnswer;
}
