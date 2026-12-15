INSERT INTO books (title, author, genre) VALUES
    ('The Hobbit', 'J. R. R. Tolkien', 'FANTASY'),
    ('Dune', 'Frank Herbert', 'SCIENCE_FICTION'),
    ('Foundation', 'Isaac Asimov', 'SCIENCE_FICTION'),
    ('The Left Hand of Darkness', 'Ursula K. Le Guin', 'SCIENCE_FICTION'),
    ('The Hound of the Baskervilles', 'Arthur Conan Doyle', 'MYSTERY'),
    ('Persuasion', 'Jane Austen', 'ROMANCE'),
    ('Dracula', 'Bram Stoker', 'HORROR'),
    ('Wolf Hall', 'Hilary Mantel', 'HISTORICAL_FICTION'),
    ('Steve Jobs', 'Walter Isaacson', 'BIOGRAPHY'),
    ('Leaves of Grass', 'Walt Whitman', 'POETRY');

-- Give each seeded book two sample chapters
INSERT INTO book_chapters (title, book_id)
SELECT CONCAT('Chapter ', chapters.chapter_number), books.id
FROM books
CROSS JOIN SYSTEM_RANGE(1, 2) AS chapters(chapter_number);

INSERT INTO books (id, title, author, genre) VALUES
    (11, 'A Guide to Middle-earth', 'Morgan Reed', 'FANTASY'),
    (12, 'A Field Guide to Dune', 'Alex Rivera', 'SCIENCE_FICTION'),
    (13, 'A Guide to Victorian London', 'Taylor Blake', 'HISTORICAL_FICTION');

INSERT INTO guides (book_id, is_illustrated) VALUES
    (11, TRUE),
    (12, FALSE),
    (13, TRUE);

ALTER TABLE books ALTER COLUMN id RESTART WITH 14;
