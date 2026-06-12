package com.facient.auth.model.response;

public record JwtResponse(String accessToken, String refreshToken, String message) {
}
