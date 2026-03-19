CREATE DATABASE IF NOT EXISTS library_guide CHARACTER SET utf8mb4;

USE library_guide;

DROP TABLE IF EXISTS book_tag;
DROP TABLE IF EXISTS book;
DROP TABLE IF EXISTS tag;
DROP TABLE IF EXISTS category;

-- -------------------------
-- CATEGORY (like city)
-- -------------------------
CREATE TABLE category
(
    category_id INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100) UNIQUE NOT NULL
);

-- -------------------------
-- TAG
-- -------------------------
CREATE TABLE tag
(
    tag_id INT AUTO_INCREMENT PRIMARY KEY,
    name   VARCHAR(100) UNIQUE NOT NULL
);

-- -------------------------
-- BOOK (like attraction)
-- -------------------------
CREATE TABLE book
(
    book_id     INT AUTO_INCREMENT PRIMARY KEY,
    title       VARCHAR(150) NOT NULL,
    description VARCHAR(500),
    category_id INT NOT NULL,
    FOREIGN KEY (category_id) REFERENCES category(category_id)
);

-- -------------------------
-- BOOK_TAG (junction table)
-- -------------------------
CREATE TABLE book_tag
(
    book_id INT NOT NULL,
    tag_id  INT NOT NULL,
    PRIMARY KEY (book_id, tag_id),
    FOREIGN KEY (book_id) REFERENCES book(book_id),
    FOREIGN KEY (tag_id) REFERENCES tag(tag_id)
);
