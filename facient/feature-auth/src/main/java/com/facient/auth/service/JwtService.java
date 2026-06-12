package com.facient.auth.service;

import com.facient.common.constants.AppConstants;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtService {

    private static final Logger LOGGER = LoggerFactory.getLogger(JwtService.class);

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration;

    @Value("${jwt.refreshExpiration}")
    private long refreshExpiration;

    private Key key;

    @PostConstruct
    public void init() {
        LOGGER.info("JWT Service initialized");
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    // ---------------- CORE TOKEN BUILDER ----------------

    private String buildToken(String username,
                              Long userId,
                              String roleName,
                              long validity,
                              boolean isRefresh) {

        JwtBuilder builder = Jwts.builder()
                .setSubject(username)
                .claim(AppConstants.USER_ID, userId)
                .claim(AppConstants.ROLE_NAME, roleName)
                .setIssuer(AppConstants.FACIENT_API)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + validity))
                .signWith(key, SignatureAlgorithm.HS512);

        if (isRefresh) {
            builder.claim(AppConstants.TYPE, AppConstants.REFRESH);
        }

        return builder.compact();
    }

    // ---------------- ACCESS TOKEN ----------------

    public String generateToken(String username, String roleName, Long userId) {
        LOGGER.debug("Generating access token for {}", username);
        return buildToken(username, userId, roleName, expiration, false);
    }

    // ---------------- REFRESH TOKEN ----------------

    public String generateRefreshToken(String username, String roleName, Long userId) {
        LOGGER.debug("Generating refresh token for {}", username);
        return buildToken(username, userId, roleName, refreshExpiration, true);
    }

    // ---------------- PARSE TOKEN ----------------

    public Claims extractAllClaims(String token) {
        LOGGER.debug("Parsing JWT token");

        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // ---------------- VALIDATION ----------------

    public boolean isTokenValid(String token, String username) {
        LOGGER.info("JWT validated for user: {}", username);
        try {

            Claims claims = extractAllClaims(token);

            String extractedUsername = claims.getSubject();
            Date expirationDate = claims.getExpiration();

            boolean valid = extractedUsername.equals(username)
                    && expirationDate.after(new Date());

            LOGGER.debug("Token validation result for {}: {}", username, valid);

            return valid;

        } catch (Exception ex) {
            LOGGER.warn("Invalid JWT token: {}", ex.getMessage());
            return false;
        }
    }

    // ---------------- EXTRACT HELPERS ----------------

    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    public Long extractUserId(String token) {
        return extractAllClaims(token).get(AppConstants.USER_ID, Long.class);
    }

    public String extractRole(String token) {
        return extractAllClaims(token).get(AppConstants.ROLE_NAME, String.class);
    }

    public boolean isRefreshToken(String token) {
        Claims claims = extractAllClaims(token);
        return AppConstants.REFRESH.equals(claims.get(AppConstants.TYPE));
    }
}