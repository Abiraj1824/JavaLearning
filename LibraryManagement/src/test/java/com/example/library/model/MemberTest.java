package com.example.library.model;

import com.example.library.exception.ValidationException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MemberTest {
    @Test void createsMemberWithExpectedValues() {
        Member member = new Member("M001", "Arun", "arun@example.com");
        assertEquals("M001", member.getMemberId());
        assertEquals("Arun", member.getName());
        assertEquals("arun@example.com", member.getEmail());
    }

    @Test void rejectsInvalidEmail() {
        assertThrows(ValidationException.class,
                () -> new Member("M001", "Arun", "invalid-email"));
    }
}
