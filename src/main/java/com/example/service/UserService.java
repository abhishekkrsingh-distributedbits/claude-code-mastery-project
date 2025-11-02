package com.example.service;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;
import java.util.Optional;

/**
 * Service layer for user-related business logic.
 *
 * LEARNING NOTE: Contains various performance and design issues
 * for optimization practice.
 */
@Service
public class UserService {

    // ISSUE: Using HashMap instead of concurrent collection
    private final Map<String, UserProfile> users = new HashMap<>();

    public UserService() {
        // Initialize with demo data
        users.put("admin", new UserProfile("admin", "admin@example.com", "System Administrator"));
        users.put("user", new UserProfile("user", "user@example.com", "Regular User"));
    }

    /**
     * Find user by username.
     *
     * FIXED: Returns Optional instead of null, added null check
     * Still has: Thread-unsafe access to HashMap
     */
    public Optional<UserProfile> findUserByUsername(String username) {
        if (username == null || username.isBlank()) {
            return Optional.empty();
        }
        // ISSUE: Thread-unsafe access to HashMap
        return Optional.ofNullable(users.get(username));
    }

    /**
     * Update user profile.
     *
     * FIXED:
     * - Added validation
     * - Added null checks
     * Still has: Thread safety issues
     */
    public void updateUser(String username, String email, String bio) {
        // FIXED: Add null/blank validation
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be null or blank");
        }

        UserProfile user = users.get(username);
        // FIXED: Check if user exists before updating
        if (user == null) {
            throw new IllegalArgumentException("User not found: " + username);
        }

        // FIXED: Validate email and bio before setting
        if (email != null) {
            user.setEmail(email);
        }
        if (bio != null) {
            user.setBio(bio);
        }
    }

    /**
     * Search users by query.
     *
     * INTENTIONAL PERFORMANCE ISSUES:
     * - Inefficient linear search
     * - Creates new list for every search
     * - No caching
     * - String concatenation in loop (if used)
     */
    public List<UserProfile> searchUsers(String query) {
        List<UserProfile> results = new ArrayList<>();

        // ISSUE: Linear search O(n) - could use index
        for (UserProfile user : users.values()) {
            String searchText = user.getUsername() + " " +
                               user.getEmail() + " " +
                               user.getBio();

            // ISSUE: Case-sensitive search, inefficient contains
            if (searchText.contains(query)) {
                results.add(user);
            }
        }

        return results;
    }

    /**
     * Get all users - PERFORMANCE ISSUE.
     */
    public List<UserProfile> getAllUsers() {
        // ISSUE: Returns all users without pagination
        // ISSUE: Could be thousands of users
        return new ArrayList<>(users.values());
    }

    /**
     * Batch update users - PERFORMANCE ISSUE.
     */
    public void batchUpdateUsers(List<String> usernames, String newBio) {
        // ISSUE: N+1 problem - individual updates instead of batch
        for (String username : usernames) {
            UserProfile user = users.get(username);
            if (user != null) {
                user.setBio(newBio);
            }
        }
    }

    /**
     * Generate report - MEMORY ISSUE.
     */
    public String generateUserReport() {
        // ISSUE: String concatenation in loop
        String report = "";
        for (UserProfile user : users.values()) {
            report += user.getUsername() + ": " + user.getEmail() + "\n";
        }
        return report;
    }

    /**
     * UserProfile model class.
     */
    public static class UserProfile {
        private String username;
        private String email;
        private String bio;

        public UserProfile(String username, String email, String bio) {
            this.username = username;
            this.email = email;
            this.bio = bio;
        }

        public String getUsername() { return username; }
        public String getEmail() { return email; }
        public String getBio() { return bio; }

        public void setEmail(String email) { this.email = email; }
        public void setBio(String bio) { this.bio = bio; }
    }
}
