package com.facient.auth.model.request;

import lombok.Data;

@Data
public class ResetPasswordRequest {

    private String username;
    private String newPassword;

}
