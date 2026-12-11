package com.example.library.util;

import com.example.library.exception.ValidationException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidatorTest {
    @Test void acceptsValidIsbnAndRemovesHyphens() {
        assertEquals("9780132350884", Validator.requireValidIsbn("978-0132350884"));
    }

    @Test void rejectsInvalidIsbn() {
        assertThrows(ValidationException.class, () -> Validator.requireValidIsbn("123"));
    }

    @Test void rejectsBlankName() {
        assertThrows(ValidationException.class, () -> Validator.requireNonBlank(" ", "Name"));
    }

    @Test void acceptsValidEmail() {
        assertEquals("user@example.com", Validator.requireValidEmail("user@example.com"));
    }

    @Test void rejectsInvalidEmail() {
        assertThrows(ValidationException.class, () -> Validator.requireValidEmail("not-an-email"));
    }
}
