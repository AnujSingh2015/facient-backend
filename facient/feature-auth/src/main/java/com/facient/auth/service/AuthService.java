package com.facient.auth.service;

import com.facient.auth.model.dto.CustomUserDetails;
import com.facient.auth.model.response.JwtResponse;
import com.facient.common.constants.AppConstants;
import com.facient.common.enums.RoleType;
import com.facient.auth.repository.UserRepository;
import com.facient.auth.model.request.SignupRequest;
import com.facient.auth.model.entity.User;
import com.facient.auth.model.entity.Role;
import com.facient.auth.repository.RoleRepository;

import com.facient.common.exception.GlobalExceptionHandler;
import com.facient.common.exception.customexception.RoleNotFoundException;
import com.facient.common.exception.customexception.UsernameAlreadyExistsException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@RequiredArgsConstructor
@Service
public class AuthService implements UserDetailsService {

    private static final Logger LOGGER = LoggerFactory.getLogger(AuthService.class);

    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final AuthenticationConfiguration authConfig;

    // ---------------- AUTH ----------------

    @Override
    public UserDetails loadUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .map(CustomUserDetails::new)
                .orElseThrow(() ->
                        new GlobalExceptionHandler.UserNotFoundException(username));
    }

    public JwtResponse authenticate(String username, String password) {
        LOGGER.info("Login attempt for user: {}", username);
        try {
            LOGGER.debug("Authenticating credentials for user: {}", username);
            authConfig.getAuthenticationManager().authenticate(
                    new UsernamePasswordAuthenticationToken(username, password)
            );
            LOGGER.info("Authentication successful for user: {}", username);
        } catch (Exception ex) {
            throw new BadCredentialsException(AppConstants.INVALID_USERNAME_PASSWORD);
        }

        User user = getUserUsername(username);

        String accessToken = jwtService.generateToken(
                user.getUsername(),
                user.getRole().getName(),
                user.getId()
        );
        LOGGER.info("Access & Refresh tokens generated for user: {}", username);
        LOGGER.info("Access token: {}", accessToken);
        String refreshToken = jwtService.generateRefreshToken(
                user.getUsername(),
                user.getRole().getName(),
                user.getId()
        );

        LOGGER.info("JWT generated for user: {}", username);

        return new JwtResponse(
                accessToken,
                refreshToken,
                AppConstants.LOGIN_SUCCESS_LOG + username
        );
    }

    // ---------------- USER ----------------

    public User getUserUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new GlobalExceptionHandler.UserNotFoundException(username));
    }

    public boolean checkUserExists(String username) {
        return userRepository.existsByUsername(username);
    }

    public boolean isUserExists(String username) {
        return checkUserExists(username);
    }

    public User registerUser(User user) {
        if (checkUserExists(user.getUsername())) {
            throw new UsernameAlreadyExistsException(user.getUsername());
        }
        return userRepository.save(user);
    }

    // ---------------- SIGNUP BUILD ----------------

    public User buildUser(SignupRequest req) {

        String roleName = Optional.ofNullable(req.getRole())
                .filter(r -> !r.isBlank())
                .map(String::trim)
                .map(String::toUpperCase)
                .orElse(RoleType.USER.name());

        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new RoleNotFoundException(roleName));

        return User.builder()
                .username(req.getUsername().trim())
                .email(req.getEmail().trim().toLowerCase())
                .password(passwordEncoder.encode(req.getPassword()))
                .phone(req.getPhone())
                .role(role)
                .securityQuestion(req.getSecurityQuestion())
                .securityAnswer(req.getSecurityAnswer())
                .isActive(true)
                .isVerified(false)
                .build();
    }

    // ---------------- SECURITY Q&A ----------------

    public String getSecurityQuestion(String username) {
        return userRepository.findByUsername(username)
                .map(User::getSecurityQuestion)
                .orElseThrow(() ->
                        new GlobalExceptionHandler.UserNotFoundException(username));
    }

    public boolean verifySecurityAnswer(String username, String answer) {
        LOGGER.info("Verifying security answer for {}", username);

        return userRepository.findByUsername(username)
                .map(user -> {
                    String stored = user.getSecurityAnswer();
                    if (stored == null) return false;

                    String trimmed = answer.trim();

                    return (stored.startsWith("$2a$") || stored.startsWith("$2b$"))
                            ? passwordEncoder.matches(trimmed, stored)
                            : stored.equalsIgnoreCase(trimmed);
                })
                .orElse(false);
    }

    public boolean resetPassword(String username, String newPassword) {
        return userRepository.findByUsername(username)
                .map(user -> {
                    user.setPassword(passwordEncoder.encode(newPassword));
                    userRepository.save(user);
                    return true;
                })
                .orElse(false);
    }

    public void setSecurityAnswer(User user, String answer) {
        user.setSecurityAnswer(passwordEncoder.encode(answer));
        userRepository.save(user);
    }

    // ---------------- CURRENT USER HELPERS ----------------

    private CustomUserDetails getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !(auth.getPrincipal() instanceof CustomUserDetails userDetails)) {
            throw new IllegalStateException("User not authenticated");
        }

        return userDetails;
    }

    public Long getCurrentUserId() {
        return getCurrentUser().getId();
    }

    public String getCurrentUsername() {
        return getCurrentUser().getUsername();
    }

    public String getCurrentEmail() {
        return getCurrentUser().getEmail();
    }

    public String getCurrentRole() {
        return getCurrentUser().getRole();
    }
}