
package com.example.library.app;

import com.example.library.exception.LibraryException;
import com.example.library.model.Book;
import com.example.library.model.Member;
import com.example.library.repository.BookRepository;
import com.example.library.repository.MemberRepository;
import com.example.library.service.LibraryService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        LibraryService library = new LibraryService(
                new BookRepository(), new MemberRepository());

        Scanner scanner = new Scanner(System.in);

        try {
            library.addBook(new Book("9780132350884", "Java Programming", "Ramesh Kumar"));
            library.addBook(new Book("9781491950357", "Python Basics", "Suresh Reddy"));
            library.registerMember(new Member("M001", "Arun", "arun@example.com"));

            int choice;

            do {
                System.out.println("\n=== Library Management System ===");
                System.out.println("1. Add Book");
                System.out.println("2. View All Books");
                System.out.println("3. Register Member");
                System.out.println("4. Issue Book");
                System.out.println("5. Return Book");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");

                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Enter ISBN: ");
                        String isbn = scanner.nextLine();

                        System.out.print("Enter Book Name: ");
                        String title = scanner.nextLine();

                        System.out.print("Enter Author Name: ");
                        String author = scanner.nextLine();

                        library.addBook(new Book(isbn, title, author));
                        System.out.println("Book added successfully!");
                        break;

                    case 2:
                        System.out.println("\nBooks:");
                        library.getAllBooks().forEach(System.out::println);
                        break;

                    case 3:
                        System.out.print("Enter Member ID: ");
                        String memberId = scanner.nextLine();

                        System.out.print("Enter Member Name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter Email: ");
                        String email = scanner.nextLine();

                        library.registerMember(new Member(memberId, name, email));
                        System.out.println("Member registered successfully!");
                        break;

                    case 4:
                        System.out.print("Enter ISBN: ");
                        String issueIsbn = scanner.nextLine();

                        System.out.print("Enter Member ID: ");
                        String issueMember = scanner.nextLine();

                        library.issueBook(issueIsbn, issueMember);
                        System.out.println("Book issued successfully!");
                        break;

                    case 5:
                        System.out.print("Enter ISBN: ");
                        String returnIsbn = scanner.nextLine();

                        System.out.print("Enter Member ID: ");
                        String returnMember = scanner.nextLine();

                        library.returnBook(returnIsbn, returnMember);
                        System.out.println("Book returned successfully!");
                        break;

                    case 6:
                        System.out.println("Thank you for using the Library Management System!");
                        break;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                }

            } while (choice != 6);

        } catch (LibraryException exception) {
            System.err.println("Library operation failed: " + exception.getMessage());
        }

        scanner.close();
    }
}
