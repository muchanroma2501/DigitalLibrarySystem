DROP TABLE IF EXISTS books;

CREATE TABLE books (
                       id SERIAL PRIMARY KEY,
                       title VARCHAR(255) NOT NULL,
                       author VARCHAR(255) NOT NULL,
                       year INT,
                       available BOOLEAN DEFAULT TRUE
);

CREATE UNIQUE INDEX idx_books_title_author ON books(title, author);

INSERT INTO books(title, author, year, available)
VALUES
    ('1984', 'George Orwell', 1949, TRUE),
    ('Clean Code', 'Robert Martin', 2008, TRUE);
