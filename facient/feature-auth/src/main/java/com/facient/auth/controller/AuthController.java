package com.facient.auth.controller;

import com.facient.common.constants.AppConstants;
import com.facient.common.response.Response;
import com.facient.auth.repository.UserRepository;
import com.facient.auth.security.PasswordConfig;
import com.facient.auth.service.AuthService;
import com.facient.auth.service.JwtService;
import com.facient.auth.model.response.JwtResponse;
import com.facient.auth.model.response.ApiResponse;
import com.facient.auth.model.request.LoginRequest;
import com.facient.auth.model.request.SignupRequest;
import com.facient.auth.model.request.ResetPasswordRequest;
import com.facient.auth.model.dto.UserDTO;
import com.facient.auth.model.entity.User;
import com.facient.auth.utils.mapper.AuthMapper;


import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;

import org.springframework.http.*;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Date;
import java.util.Map;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private static final Logger LOGGER = LoggerFactory.getLogger(AuthController.class);

    private final AuthService authService;
    private final JwtService jwtService;
    private final UserRepository userRepository;

    // ---------------- LOGIN ----------------

    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@RequestBody LoginRequest req) {
        LOGGER.info(AppConstants.LOGIN_INITIATED, req.getUsername());

        JwtResponse response =
                authService.authenticate(req.getUsername(), req.getPassword());

        return ResponseEntity.ok(response);
    }

    // ---------------- SIGNUP ----------------

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<UserDTO>> signup(@RequestBody SignupRequest req) {
        LOGGER.info("Signup request: {}", req.getUsername());

        User user = authService.buildUser(req);
        User saved = authService.registerUser(user);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        AppConstants.USER_REGISTERED_SUCCESS,
                        AuthMapper.toDTO(saved)
                )
        );
    }

    // ---------------- FORGOT PASSWORD (INIT) ----------------

    @PostMapping("/forgot-password")
    public ResponseEntity<Response> forgotPassword(@RequestBody LoginRequest req) {

        LOGGER.info("Forgot password initiated for {}", req.getUsername());

        if (!authService.checkUserExists(req.getUsername())) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Response(false, AppConstants.USERNAME_DOES_NOT_EXISTS));
        }

        return ResponseEntity.ok(
                new Response(true, AppConstants.PASSWORD_RESET_SUCCESS)
        );
    }

    // ---------------- SECURITY QUESTION ----------------

    @GetMapping("/security-question/{username}")
    public ResponseEntity<?> getSecurityQuestion(@PathVariable String username) {

        LOGGER.info("Fetching security question for {}", username);

        String question = authService.getSecurityQuestion(username);

        return ResponseEntity.ok(
                Map.of(AppConstants.SECURITY_QUESTION, question)
        );
    }

    // ---------------- VERIFY SECURITY ANSWER ----------------

    @PostMapping("/verify-answer")
    public ResponseEntity<Response> verifyAnswer(@RequestBody Map<String, String> payload) {

        String username = payload.get(AppConstants.USER_NAME);
        String answer = payload.get(AppConstants.ANSWER);

        LOGGER.info("Verifying security answer for {}", username);

        boolean valid = authService.verifySecurityAnswer(username, answer);

        if (!valid) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new Response(false, AppConstants.INVALID_ANSWER));
        }

        return ResponseEntity.ok(
                new Response(true, AppConstants.SECURITY_ANSWER_VALID)
        );
    }

    // ---------------- RESET PASSWORD ----------------

    @PostMapping("/reset-password")
    public ResponseEntity<Response> resetPassword(@RequestBody ResetPasswordRequest request) {

        LOGGER.info("Reset password request for {}", request.getUsername());

        boolean updated = authService.resetPassword(
                request.getUsername(),
                request.getNewPassword()
        );

        if (!updated) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Response(false, AppConstants.USER_NOT_FOUND));
        }

        return ResponseEntity.ok(
                new Response(true, AppConstants.PASSWORD_RESET_SUCCESS)
        );
    }

    // ---------------- REFRESH TOKEN ----------------

    @PostMapping("/refresh")
    public ResponseEntity<?> refreshToken(@RequestBody Map<String, String> req) {

        LOGGER.info("Refresh token request received");

        String refreshToken = req.get(AppConstants.REFRESH_TOKEN);

        Claims claims = jwtService.extractAllClaims(refreshToken);

        // validate token type
        if (!AppConstants.REFRESH.equals(claims.get(AppConstants.TYPE))) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(AppConstants.INVALID_REFRESH_TOKEN);
        }

        // validate expiry
        if (claims.getExpiration().before(new Date())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(AppConstants.REFRESH_TOKEN_EXPIRED);
        }

        String username = claims.getSubject();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException(AppConstants.USER_NOT_FOUND + username));

        String newAccessToken = jwtService.generateToken(
                user.getUsername(),
                user.getRole().getName(),
                user.getId()
        );

        return ResponseEntity.ok(
                Map.of(AppConstants.ACCESS_TOKEN, newAccessToken)
        );
    }
}