package com.facient.auth.security;

import com.facient.auth.service.AuthService;
import com.facient.auth.service.JwtService;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;


import java.io.IOException;

@RequiredArgsConstructor
@Component
public class JwtFilter extends OncePerRequestFilter {

    private static final Logger LOGGER = LoggerFactory.getLogger(JwtFilter.class);

    private static final String BEARER_PREFIX = "Bearer ";

    private final JwtService jwtService;
    private final AuthService authService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    @NonNull HttpServletResponse response,
                                    @NonNull FilterChain filterChain)
            throws ServletException, IOException {
        LOGGER.info("Incoming request: {}", request.getRequestURI());
        String authHeader = request.getHeader("Authorization");

        if (!isBearerToken(authHeader)) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = extractToken(authHeader);
        LOGGER.info("Authorization header found, extracting JWT");
        LOGGER.info("JWT token: {}", token);
        Claims claims;
        String username;

        try {
            claims = jwtService.extractAllClaims(token);
            LOGGER.info("JWT parsed successfully");
            username = claims.getSubject();
            LOGGER.info("Username from token: {}", username);
        } catch (Exception ex) {
            LOGGER.warn("Invalid JWT token: {}", ex.getMessage());
            filterChain.doFilter(request, response);
            return;
        }

        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            UserDetails userDetails = authService.loadUserByUsername(username);
            LOGGER.info("AUTHORITIES: {}", userDetails.getAuthorities());
            if (jwtService.isTokenValid(token, username)) {
                LOGGER.info("JWT validated for user: {}", username);
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities()
                        );

                authentication.setDetails(
                        new WebAuthenticationDetailsSource().buildDetails(request)
                );

                SecurityContextHolder.getContext().setAuthentication(authentication);
                LOGGER.info("AUTH IN CONTEXT: {}", SecurityContextHolder.getContext().getAuthentication());
                LOGGER.info("User authenticated in SecurityContext: {}", username);
            }
        }

        filterChain.doFilter(request, response);
        LOGGER.info("Request passed JwtFilter, continuing chain");
    }

    // ---------------- HELPERS ----------------

    private boolean isBearerToken(String header) {

        return header != null && header.startsWith(BEARER_PREFIX);
    }

    private String extractToken(String header) {

        return header.substring(BEARER_PREFIX.length());
    }
}