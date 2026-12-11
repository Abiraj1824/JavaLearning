package com.example.library.app;

import com.example.library.exception.BookNotFoundException;
import com.example.library.exception.ValidationException;
import com.example.library.model.Book;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ExceptionExamplesTest {
    @Test void invalidBookThrowsValidationException() {
        assertThrows(ValidationException.class,
                () -> new Book("wrong", "Java Basics", "A. Writer"));
    }

    @Test void customBookNotFoundExceptionCanBeThrown() {
        assertThrows(BookNotFoundException.class,
                () -> { throw new BookNotFoundException("Missing book"); });
    }
}
