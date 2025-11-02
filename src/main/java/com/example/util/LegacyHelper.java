package com.example.util;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;

/**
 * Legacy utility class with outdated patterns.
 *
 * LEARNING NOTE: This class uses deprecated/legacy Java patterns
 * for refactoring practice.
 */
public class LegacyHelper {

    // ISSUE: Using Vector instead of ArrayList (outdated)
    private static Vector<String> cache = new Vector<>();

    // ISSUE: SimpleDateFormat is not thread-safe
    private static SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    /**
     * Format date - THREAD SAFETY ISSUE.
     */
    public static String formatDate(Date date) {
        // ISSUE: SimpleDateFormat is not thread-safe
        return dateFormat.format(date);
    }

    /**
     * Add to cache - OUTDATED COLLECTION.
     */
    public static void addToCache(String value) {
        // ISSUE: Vector is synchronized but outdated
        // Modern code should use CopyOnWriteArrayList or similar
        cache.add(value);
    }

    /**
     * String utilities - INEFFICIENT IMPLEMENTATION.
     */
    public static String concatenateStrings(String[] strings) {
        // ISSUE: String concatenation in loop
        String result = "";
        for (String s : strings) {
            result = result + s + ",";
        }
        return result;
    }

    /**
     * Check if string is empty - OUTDATED PATTERN.
     */
    public static boolean isEmpty(String str) {
        // ISSUE: Should use StringUtils or Java 11+ isBlank()
        return str == null || str.equals("");
    }

    /**
     * Clone object - DEPRECATED PATTERN.
     */
    public static Object cloneObject(Object obj) throws CloneNotSupportedException {
        // ISSUE: Using clone() which is problematic
        // Should use copy constructors or serialization
        if (obj instanceof Cloneable) {
            try {
                return obj.getClass().getMethod("clone").invoke(obj);
            } catch (Exception e) {
                throw new CloneNotSupportedException("Failed to clone object: " + e.getMessage());
            }
        }
        throw new CloneNotSupportedException();
    }

    /**
     * Sleep thread - POOR ERROR HANDLING.
     */
    public static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            // ISSUE: Swallowing exception
            // Should restore interrupt status
        }
    }

    /**
     * Parse integer - FIXED NULL SAFETY ISSUE.
     */
    public static int parseInt(String value) {
        // FIXED: Added null check and proper error handling
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Value cannot be null or blank");
        }

        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid integer format: " + value, e);
        }
    }
}
