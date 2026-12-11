# Library Management System

A console-based Java 21 application for managing books and library members. It demonstrates object-oriented programming, packages, collections, input validation, custom exceptions, Maven, and JUnit 5 testing.

## Features
- Add and list books and members
- Search for books and members
- Issue an available book to a registered member
- Return an issued book
- Validate ISBN, names, and email addresses
- Handle errors using eight custom exception classes

## Requirements
- JDK 21 or later
- Maven 3.9 or later

## Run
```bash
mvn clean test
mvn package
java -cp target/classes com.example.library.app.Main
```

## Project structure
- `app`: application entry point and exception demonstrations
- `exception`: custom exception classes
- `model`: Book and Member domain classes
- `repository`: in-memory data storage
- `service`: library business rules
- `util`: input validation
- `src/test`: JUnit 5 unit tests

The data is stored in memory and resets when the application exits.
