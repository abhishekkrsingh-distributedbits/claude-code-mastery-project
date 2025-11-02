package com.example.util;

import java.util.regex.Pattern;

/**
 * Input validation utilities.
 *
 * LEARNING NOTE: This demonstrates proper validation patterns
 * but could be enhanced with more robust checks.
 */
public class ValidationUtil {

    private static final Pattern EMAIL_PATTERN =
        Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private static final Pattern USERNAME_PATTERN =
        Pattern.compile("^[a-zA-Z0-9_]{3,20}$");

    /**
     * Validate email format.
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.isBlank()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * Validate username format.
     * - 3-20 characters
     * - Alphanumeric and underscore only
     */
    public static boolean isValidUsername(String username) {
        if (username == null || username.isBlank()) {
            return false;
        }
        return USERNAME_PATTERN.matcher(username).matches();
    }

    /**
     * Validate password strength.
     * INTENTIONAL ISSUE: Weak password requirements
     */
    public static boolean isValidPassword(String password) {
        // ISSUE: Too weak - should require:
        // - Minimum 8 characters
        // - At least one uppercase
        // - At least one lowercase
        // - At least one digit
        // - At least one special character
        return password != null && password.length() >= 6;
    }

    /**
     * Sanitize input to prevent XSS.
     * INTENTIONAL ISSUE: Incomplete sanitization
     */
    public static String sanitizeInput(String input) {
        if (input == null) {
            return "";
        }
        // ISSUE: Basic escaping only - not comprehensive
        return input.replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\"", "&quot;");
        // MISSING: Many other XSS vectors
    }

    /**
     * Check if string contains SQL injection patterns.
     * INTENTIONAL ISSUE: Blacklist approach is insufficient
     */
    public static boolean containsSqlInjection(String input) {
        if (input == null) {
            return false;
        }
        // ISSUE: Blacklist approach - should use parameterized queries instead
        String lower = input.toLowerCase();
        return lower.contains("drop table") ||
               lower.contains("delete from") ||
               lower.contains("insert into") ||
               lower.contains("update ") ||
               lower.contains("--") ||
               lower.contains(";");
    }
}
