package com.example.library.util;

import com.example.library.exception.ValidationException;

public final class Validator {
    private Validator() { }

    public static String requireNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new ValidationException(fieldName + " cannot be blank.");
        }
        return value.trim();
    }

    public static String requireValidIsbn(String isbn) {
        String value = requireNonBlank(isbn, "ISBN");
        String compact = value.replace("-", "").replace(" ", "");
        if (!compact.matches("(?:[0-9]{10}|[0-9]{13})")) {
            throw new ValidationException("ISBN must contain 10 or 13 digits.");
        }
        return compact;
    }

    public static String requireValidEmail(String email) {
        String value = requireNonBlank(email, "Email");
        if (!value.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new ValidationException("Please provide a valid email address.");
        }
        return value;
    }
}
