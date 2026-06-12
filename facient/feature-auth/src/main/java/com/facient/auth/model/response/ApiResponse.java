package com.facient.auth.model.response;

public record ApiResponse<T>(boolean success,String message, T data) {
}
