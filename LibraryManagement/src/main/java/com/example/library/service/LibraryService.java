
package com.example.library.service;

import com.example.library.exception.*;
import com.example.library.model.Book;
import com.example.library.model.Member;
import com.example.library.repository.BookRepository;
import com.example.library.repository.MemberRepository;

import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class LibraryService {

    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final Map<String, String> issuedBooks = new HashMap<>();

    public LibraryService(BookRepository bookRepository, MemberRepository memberRepository) {
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
    }

    public void addBook(Book book) {
        if (bookRepository.existsByIsbn(book.getIsbn())) {
            throw new DuplicateBookException("A book with ISBN " + book.getIsbn() + " already exists.");
        }
        bookRepository.save(book);
    }

    public void registerMember(Member member) {
        if (memberRepository.existsById(member.getMemberId())) {
            throw new DuplicateMemberException("Member ID " + member.getMemberId() + " is already registered.");
        }
        memberRepository.save(member);
    }

    public Book findBook(String isbn) {
        return bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new BookNotFoundException("Book not found: " + isbn));
    }

    public Member findMember(String memberId) {
        return memberRepository.findById(memberId)
                .orElseThrow(() -> new MemberNotFoundException("Member not found: " + memberId));
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    public Map<String, String> getIssuedBooks() {
        return new HashMap<>(issuedBooks);
    }

    public void issueBook(String isbn, String memberId) {
        Book book = findBook(isbn);
        findMember(memberId);

        if (!book.isAvailable()) {
            throw new BookNotAvailableException("Book is already issued: " + isbn);
        }

        book.issue();
        issuedBooks.put(isbn, memberId);
    }

    public void returnBook(String isbn, String memberId) {
        Book book = findBook(isbn);
        findMember(memberId);

        if (book.isAvailable()) {
            throw new BookAlreadyIssuedException("Book is not currently issued: " + isbn);
        }

        if (!memberId.equals(issuedBooks.get(isbn))) {
            throw new LibraryException("This book was not issued to member: " + memberId);
        }

        book.markReturned();
        issuedBooks.remove(isbn);
    }
}
