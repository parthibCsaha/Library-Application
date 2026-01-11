-- Create User table
CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL
);

-- Create Author table
CREATE TABLE authors (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    bio TEXT
);

-- Create Book table
CREATE TABLE books (
    id SERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author_id INT NOT NULL,
    published_year INT,
    genre VARCHAR(100),
    FOREIGN KEY (author_id) REFERENCES authors(id) ON DELETE CASCADE
);

-- Create Circulation table for tracking borrowed books
CREATE TABLE circulation (
    id SERIAL PRIMARY KEY,
    user_id INT NOT NULL,
    book_id INT NOT NULL,
    borrowed_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    returned_date TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (book_id) REFERENCES books(id) ON DELETE CASCADE
);

-- Index for faster queries
CREATE INDEX idx_circulation_user_id ON circulation(user_id);
CREATE INDEX idx_circulation_book_id ON circulation(book_id);
CREATE INDEX idx_circulation_returned_date ON circulation(returned_date);
CREATE INDEX idx_circulation_borrowed_date ON circulation(borrowed_date);
CREATE INDEX idx_circulation_overdue ON circulation(returned_date, borrowed_date);
CREATE INDEX idx_books_author_id ON books(author_id);
CREATE INDEX idx_books_genre ON books(genre);
CREATE INDEX idx_books_published_year ON books(published_year);

-- Insert sample users
INSERT INTO users (name, email) VALUES
    ('Alice', 'alice@example.com'),
    ('Bob', 'bob@example.com');

-- Insert sample authors
INSERT INTO authors (name, bio) VALUES
    ('J.K. Rowling', 'British author, best known for Harry Potter.'),
    ('George R.R. Martin', 'American novelist and creator of Game of Thrones.');

-- Insert sample books
INSERT INTO books (title, author_id, published_year, genre) VALUES
    ('Harry Potter and the Sorcerers Stone', 1, 1997, 'Fantasy'),
    ('Harry Potter and the Chamber of Secrets', 1, 1998, 'Fantasy'),
    ('A Game of Thrones', 2, 1996, 'Fantasy'),
    ('A Clash of Kings', 2, 1998, 'Fantasy');