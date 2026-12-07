package com.example.library.model;

import com.example.library.util.Validator;

public class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private boolean available = true;

    public Book(String isbn, String title, String author) {
        this.isbn = Validator.requireValidIsbn(isbn);
        this.title = Validator.requireNonBlank(title, "Title");
        this.author = Validator.requireNonBlank(author, "Author");
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return available; }

    public void issue() { available = false; }
    public void markReturned() { available = true; }

    @Override
    public String toString() {
        return title + " by " + author + " (ISBN: " + isbn + ", "
                + (available ? "Available" : "Issued") + ")";
    }
}
