package com.example.library.app;

import com.example.library.exception.*;
import com.example.library.model.Book;

public class ExceptionExamples {
    public static void main(String[] args) {
        try {
            new Book("INVALID", "Java Basics", "A. Writer");
        } catch (ValidationException exception) {
            System.out.println("Validation handled: " + exception.getMessage());
        }

        try {
            throw new BookNotFoundException("Requested book does not exist.");
        } catch (BookNotFoundException exception) {
            System.out.println("Custom exception handled: " + exception.getMessage());
        } finally {
            System.out.println("Exception demonstration finished.");
        }
    }
}
