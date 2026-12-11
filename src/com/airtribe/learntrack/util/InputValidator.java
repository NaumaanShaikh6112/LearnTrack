package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;

/**
 * Static validation helpers for console and service inputs.
 */
public class InputValidator {
    private InputValidator() {
        // Prevent instantiation
    }

    public static String requireNonEmpty(String value, String fieldName) throws InvalidInputException {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidInputException(fieldName + " cannot be empty.");
        }
        return value.trim();
    }

    public static int parsePositiveInt(String rawValue, String fieldName) throws InvalidInputException {
        String trimmed = requireNonEmpty(rawValue, fieldName);
        int parsed;
        try {
            parsed = Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            throw new InvalidInputException(fieldName + " must be a valid integer.");
        }
        if (parsed <= 0) {
            throw new InvalidInputException(fieldName + " must be greater than zero.");
        }
        return parsed;
    }
}
