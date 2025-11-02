package com.example.api;

import com.example.auth.AuthService;
import com.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

/**
 * REST controller for user-related operations.
 *
 * LEARNING NOTE: This class demonstrates common API patterns
 * and contains some issues for practice.
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthService authService;

    /**
     * User login endpoint.
     *
     * FIXED:
     * - Now uses Optional from AuthService
     * - Returns proper 401 Unauthorized status
     * Still missing:
     * - Input validation
     * - Rate limiting
     * - Logging
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        // FIXED: AuthService now returns Optional<String>
        Optional<String> token = authService.authenticate(
            request.getUsername(),
            request.getPassword()
        );

        if (token.isPresent()) {
            return ResponseEntity.ok(Map.of("token", token.get()));
        }

        // FIXED: Return 401 Unauthorized instead of 200 OK
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("error", "Invalid credentials"));
    }

    /**
     * Get user profile.
     *
     * FIXED:
     * - Now uses Optional from UserService
     * Still has:
     * - No authentication check
     * - Potential SQL injection if using raw queries
     */
    @GetMapping("/{username}")
    public ResponseEntity<?> getUserProfile(@PathVariable String username) {
        // FIXED: UserService now returns Optional<UserProfile>
        Optional<UserService.UserProfile> user = userService.findUserByUsername(username);

        // FIXED: Use functional approach with Optional
        return user.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Update user profile.
     *
     * INTENTIONAL ISSUES:
     * - No authorization check (users can update other users)
     * - No input sanitization
     */
    @PutMapping("/{username}")
    public ResponseEntity<?> updateProfile(
            @PathVariable String username,
            @RequestBody UserUpdateRequest request) {

        // ISSUE: No check if current user is authorized to update this profile
        userService.updateUser(username, request.getEmail(), request.getBio());

        return ResponseEntity.ok(Map.of("message", "Profile updated"));
    }

    /**
     * Search users - INTENTIONAL SECURITY ISSUE
     */
    @GetMapping("/search")
    public ResponseEntity<?> searchUsers(@RequestParam String query) {
        // ISSUE: Potential for SQL injection or XSS
        // ISSUE: No pagination - could return huge dataset
        var users = userService.searchUsers(query);
        return ResponseEntity.ok(users);
    }

    // Request DTOs
    private static class LoginRequest {
        private String username;
        private String password;

        public String getUsername() { return username; }
        public String getPassword() { return password; }
        public void setUsername(String username) { this.username = username; }
        public void setPassword(String password) { this.password = password; }
    }

    private static class UserUpdateRequest {
        private String email;
        private String bio;

        public String getEmail() { return email; }
        public String getBio() { return bio; }
        public void setEmail(String email) { this.email = email; }
        public void setBio(String bio) { this.bio = bio; }
    }
}
