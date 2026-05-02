-- Populate Authors
INSERT INTO author (name, bio) VALUES ('George Orwell', 'English novelist and essayist, famous for 1984 and Animal Farm.');
INSERT INTO author (name, bio) VALUES ('J.K. Rowling', 'British author, best known for the Harry Potter series.');
INSERT INTO author (name, bio) VALUES ('J.R.R. Tolkien', 'English writer, poet, philologist, and academic, author of The Lord of the Rings.');
INSERT INTO author (name, bio) VALUES ('Ernest Hemingway', 'American novelist, short-story writer, and journalist.');
INSERT INTO author (name, bio) VALUES ('Virginia Woolf', 'English writer, considered one of the most important modernist 20th-century authors.');
INSERT INTO author (name, bio) VALUES ('Mark Twain', 'American writer, humorist, entrepreneur, publisher, and lecturer.');
INSERT INTO author (name, bio) VALUES ('Agatha Christie', 'English writer known for her 66 detective novels and 14 short story collections.');
INSERT INTO author (name, bio) VALUES ('Stephen King', 'American author of horror, supernatural fiction, suspense, crime, and fantasy novels.');
INSERT INTO author (name, bio) VALUES ('Haruki Murakami', 'Japanese writer. His novels, essays, and short stories have been bestsellers in Japan and internationally.');
INSERT INTO author (name, bio) VALUES ('Gabriel Garcia Marquez', 'Colombian novelist, short-story writer, screenwriter, and journalist.');

-- Populate Books
INSERT INTO book (title, genre, isbn, author_id) VALUES ('1984', 'Dystopian', '978-0451524935', 1);
INSERT INTO book (title, genre, isbn, author_id) VALUES ('Harry Potter and the Sorcerer''s Stone', 'Fantasy', '978-0439708180', 2);
INSERT INTO book (title, genre, isbn, author_id) VALUES ('The Hobbit', 'Fantasy', '978-0547928227', 3);
INSERT INTO book (title, genre, isbn, author_id) VALUES ('The Old Man and the Sea', 'Literary Fiction', '978-0684801223', 4);
INSERT INTO book (title, genre, isbn, author_id) VALUES ('To the Lighthouse', 'Modernist', '978-0156907392', 5);
INSERT INTO book (title, genre, isbn, author_id) VALUES ('The Adventures of Huckleberry Finn', 'Satire', '978-0486280615', 6);
INSERT INTO book (title, genre, isbn, author_id) VALUES ('Murder on the Orient Express', 'Mystery', '978-0062073501', 7);
INSERT INTO book (title, genre, isbn, author_id) VALUES ('The Shining', 'Horror', '978-0307743657', 8);
INSERT INTO book (title, genre, isbn, author_id) VALUES ('Norwegian Wood', 'Nostalgic', '978-0375701535', 9);
INSERT INTO book (title, genre, isbn, author_id) VALUES ('One Hundred Years of Solitude', 'Magical Realism', '978-0060883287', 10);
