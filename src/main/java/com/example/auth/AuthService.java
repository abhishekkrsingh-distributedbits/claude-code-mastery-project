package com.example.auth;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Authentication service handling user login and JWT token generation.
 *
 * LEARNING NOTE: This class contains intentional issues for practice:
 * - Hardcoded secret key (security issue)
 * - Missing null checks (potential NPE)
 * - No input validation
 * - Weak error handling
 */
@Service
public class AuthService {

    // INTENTIONAL ISSUE: Hardcoded secret - should be in environment variable
    private static final String SECRET_KEY = "myHardcodedSecretKey123";
    private static final long EXPIRATION_TIME = 86400000; // 24 hours

    private final BCryptPasswordEncoder passwordEncoder;
    private final Map<String, User> userDatabase; // Simulated database

    public AuthService() {
        this.passwordEncoder = new BCryptPasswordEncoder();
        this.userDatabase = new HashMap<>();

        // Add demo users
        User admin = new User("admin", passwordEncoder.encode("admin123"), "ADMIN");
        User user = new User("user", passwordEncoder.encode("user123"), "USER");
        userDatabase.put("admin", admin);
        userDatabase.put("user", user);
    }

    /**
     * Authenticate user and return JWT token.
     *
     * FIXED ISSUES:
     * - Added null/blank checks on username/password
     * - Returns Optional instead of null
     * - Still missing: rate limiting
     */
    public Optional<String> authenticate(String username, String password) {
        // FIXED: Add null/blank validation
        if (username == null || username.isBlank() || password == null || password.isBlank()) {
            return Optional.empty();
        }

        User user = userDatabase.get(username);

        // FIXED: Check if user exists before accessing
        if (user != null && passwordEncoder.matches(password, user.getPassword())) {
            return Optional.of(generateToken(username, user.getRole()));
        }

        return Optional.empty(); // FIXED: Return Optional instead of null
    }

    /**
     * Generate JWT token for authenticated user.
     */
    private String generateToken(String username, String role) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", role);

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(SignatureAlgorithm.HS512, SECRET_KEY)
                .compact();
    }

    /**
     * Validate JWT token.
     *
     * INTENTIONAL ISSUE: No error handling for invalid tokens
     */
    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            // ISSUE: Swallowing exception without logging
            return false;
        }
    }

    /**
     * Extract username from token.
     *
     * FIXED: Added null check and exception handling, returns Optional
     */
    public Optional<String> getUsernameFromToken(String token) {
        if (token == null || token.isBlank()) {
            return Optional.empty();
        }

        try {
            String username = Jwts.parser()
                    .setSigningKey(SECRET_KEY)
                    .parseClaimsJws(token)
                    .getBody()
                    .getSubject();
            return Optional.ofNullable(username);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    /**
     * Simple User class for demonstration.
     */
    private static class User {
        private final String username;
        private final String password;
        private final String role;

        public User(String username, String password, String role) {
            this.username = username;
            this.password = password;
            this.role = role;
        }

        public String getPassword() {
            return password;
        }

        public String getRole() {
            return role;
        }
    }
}
