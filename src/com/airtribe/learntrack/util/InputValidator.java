package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;

/**
 * Utility class for validating inputs before they reach service logic.
 *
 * Demonstrates:
 *   - static methods in a utility class
 *   - throwing custom exceptions from validation logic
 *   - private constructor (not instantiable)
 */
public class InputValidator {

    private InputValidator() {}

    /**
     * Throws InvalidInputException if value is null or blank.
     */
    public static void requireNonBlank(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidInputException(fieldName + " must not be blank.");
        }
    }

    /**
     * Throws InvalidInputException if value is not positive (> 0).
     */
    public static void requirePositive(int value, String fieldName) {
        if (value <= 0) {
            throw new InvalidInputException(fieldName + " must be a positive number. Got: " + value);
        }
    }

    /**
     * Validates basic email format (contains @ and a dot after it).
     */
    public static void validateEmail(String email) {
        if (email == null || !email.contains("@") || email.indexOf('.', email.indexOf('@')) < 0) {
            throw new InvalidInputException("Invalid email format: " + email);
        }
    }
}
