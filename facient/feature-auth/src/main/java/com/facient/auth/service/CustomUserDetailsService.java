package com.facient.auth.service;



import com.facient.auth.model.dto.CustomUserDetails;
import com.facient.auth.model.entity.User;
import com.facient.auth.repository.UserRepository;
import com.facient.common.constants.AppConstants;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private static final Logger LOGGER = LoggerFactory.getLogger(CustomUserDetailsService.class);

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        LOGGER.debug("Loading user by username: {}", username);

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> {
                    LOGGER.warn("User not found: {}", username);
                    return new UsernameNotFoundException(
                            AppConstants.USER_NOT_FOUND + username
                    );
                });

        return new CustomUserDetails(user);
    }
}