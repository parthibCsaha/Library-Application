# Sisimpur Library Management System

A library management system that helps manage books, users, and borrowing. Built with Spring Boot and PostgreSQL.

---

## Features

### Core Functionality
- **User Management**: Complete CRUD operations for library users
- **Author Management**: Manage authors with biographical information
- **Book Management**: Comprehensive book catalog with availability tracking
- **Circulation System**: Book borrowing and returning with real-time tracking

### Advanced Features
- **Smart Search**: Multi-criteria book search (title, author, genre, year, availability)
- **Active Borrows Tracking**: See what books a user currently has borrowed
- **Borrower Lookup**: Find who currently has a specific book
- **Overdue Detection**: Track books not returned within configurable days
- **Real-time Availability**: Book availability updates automatically

### Technical Features
- **Clean Architecture**: Layered design with clear separation of concerns
- **Exception Handling**: Global exception handler with meaningful error messages
- **DTO Pattern**: Immutable DTOs using Java Records
- **API Response Wrapper**: Consistent response format with success messages
- **Database Optimization**: Strategic indexing for query performance
- **Validation**: Comprehensive input validation using Jakarta Validation

---

## Technologies Used
- **Backend**: Spring Boot, Spring Data JPA, Spring Web, Spring Validation
- **Database**: PostgreSQL
- **Development Tools**: Gradle, Lombok, MapStruct
- **DevOps**: Docker, Docker Compose, Bruno 
- **Libraries**: Jakarta Validation, SLF4J, Logback

---

### Api Endpoints

- **User Management**
  - `POST /users` - Create a new user
  - `GET /users/{id}` - Get user details by ID
  - `PUT /users/{id}` - Update user information
  - `DELETE /users/{id}` - Delete a user
  - `GET /users` - List all users

- **Author Management**
  - `POST /authors` - Create a new author
  - `GET /authors/{id}` - Get author details by ID
  - `PUT /authors/{id}` - Update author information
  - `DELETE /authors/{id}` - Delete an author
  - `GET /authors` - List all authors

- **Book Management**
  - `POST /books` - Add a new book
  - `GET /books/{id}` - Get book details by ID
  - `PUT /books/{id}` - Update book information
  - `DELETE /books/{id}` - Delete a book
  - `GET /books` - List all books
  - `GET /books/search` - Search books by criteria

- **Circulation System**
  - `POST /borrow` - Borrow a book
  - `POST /return` - Return a book
  - `GET /users/{id}/borrows` - Get active borrows for a user
  - `GET /books/{id}/borrower` - Get current borrower of a book
  - `GET /overdue` - List overdue books

---
