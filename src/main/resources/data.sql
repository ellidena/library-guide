INSERT INTO category (name)
VALUES ("Fantasy"),      -- 1
       ("Science"),      -- 2
       ("Romance"),      -- 3
       ("History"),      -- 4
       ("Philosophy");   -- 5

INSERT INTO tag (name)
VALUES ("Magic"),        -- 1
       ("Adventure"),    -- 2
       ("Love"),         -- 3
       ("War"),          -- 4
       ("Space");        -- 5

INSERT INTO book (title, description, category_id)
VALUES ("The Dragon's Path", "Epic fantasy adventure", 1), -- 1
       ("Quantum Realms", "A journey through physics", 2); -- 2

INSERT INTO book_tag (book_id, tag_id)
VALUES (1, 1),
       (1, 2),
       (2, 4),
       (2, 5);
