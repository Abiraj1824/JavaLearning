package com.example.library.repository;

import com.example.library.model.Book;
import java.util.*;

public class BookRepository {
    private final Map<String, Book> books = new LinkedHashMap<>();

    public void save(Book book) { books.put(book.getIsbn(), book); }
    public Optional<Book> findByIsbn(String isbn) { return Optional.ofNullable(books.get(isbn)); }
    public boolean existsByIsbn(String isbn) { return books.containsKey(isbn); }
    public List<Book> findAll() { return new ArrayList<>(books.values()); }
}
