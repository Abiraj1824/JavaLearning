package com.example.library.model;

import com.example.library.exception.ValidationException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BookTest {
    @Test void createsBookWithExpectedValues() {
        Book book = new Book("9780132350884", "Clean Code", "Robert C. Martin");
        assertEquals("Clean Code", book.getTitle());
        assertEquals("Robert C. Martin", book.getAuthor());
        assertTrue(book.isAvailable());
    }

    @Test void rejectsInvalidIsbn() {
        assertThrows(ValidationException.class,
                () -> new Book("bad-isbn", "Title", "Author"));
    }

    @Test void issueAndReturnChangeAvailability() {
        Book book = new Book("9780132350884", "Clean Code", "Robert C. Martin");
        book.issue();
        assertFalse(book.isAvailable());
        book.markReturned();
        assertTrue(book.isAvailable());
    }
}
