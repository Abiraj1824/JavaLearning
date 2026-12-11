package com.example.library.service;

import com.example.library.exception.*;
import com.example.library.model.Book;
import com.example.library.model.Member;
import com.example.library.repository.BookRepository;
import com.example.library.repository.MemberRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LibraryServiceTest {
    private LibraryService service;

    @BeforeEach
    void setUp() {
        service = new LibraryService(new BookRepository(), new MemberRepository());
        service.addBook(new Book("9780132350884", "Clean Code", "Robert C. Martin"));
        service.registerMember(new Member("M001", "Arun", "arun@example.com"));
    }

    @Test void addsAndFindsBook() {
        assertEquals("Clean Code", service.findBook("9780132350884").getTitle());
    }

    @Test void rejectsDuplicateBook() {
        assertThrows(DuplicateBookException.class,
                () -> service.addBook(new Book("9780132350884", "Another Title", "Author")));
    }

    @Test void rejectsUnknownBook() {
        assertThrows(BookNotFoundException.class, () -> service.findBook("9780000000000"));
    }

    @Test void rejectsUnknownMember() {
        assertThrows(MemberNotFoundException.class, () -> service.findMember("M999"));
    }

    @Test void issuesAndReturnsBook() {
        service.issueBook("9780132350884", "M001");
        assertFalse(service.findBook("9780132350884").isAvailable());
        service.returnBook("9780132350884", "M001");
        assertTrue(service.findBook("9780132350884").isAvailable());
    }

    @Test void cannotIssueBookTwice() {
        service.issueBook("9780132350884", "M001");
        assertThrows(BookNotAvailableException.class,
                () -> service.issueBook("9780132350884", "M001"));
    }

    @Test void cannotReturnBookThatIsAvailable() {
        assertThrows(BookAlreadyIssuedException.class,
                () -> service.returnBook("9780132350884", "M001"));
    }

    @Test void rejectsDuplicateMember() {
        assertThrows(DuplicateMemberException.class,
                () -> service.registerMember(new Member("M001", "Other", "other@example.com")));
    }
}
