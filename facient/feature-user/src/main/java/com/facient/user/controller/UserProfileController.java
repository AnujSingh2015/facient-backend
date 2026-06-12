package com.facient.user.controller;


import com.facient.user.model.dto.UserProfileDTO;
import com.facient.user.service.UserProfileService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserProfileController {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(UserProfileController.class);

    private final UserProfileService userProfileService;

    // ---------------- GET PROFILE ----------------
    @GetMapping("/profile")
    public ResponseEntity<UserProfileDTO> getProfile(Authentication authentication) {
        LOGGER.info("getProfile()");
        String username = (authentication != null)
                ? authentication.getName()
                : "UNKNOWN";

        LOGGER.info("Fetching user profile for username={}", username);

        UserProfileDTO profile =
                userProfileService.getUserProfile(authentication);

        return ResponseEntity.ok(profile);
    }
}