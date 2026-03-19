package com.libraryguide.repository;


import com.libraryguide.model.Book;
import com.libraryguide.model.Category;
import com.libraryguide.model.Tag;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class LibraryRepository {
    private final JdbcTemplate jdbc;

    public LibraryRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // ---------------------------------------------------------
    // RowMappers
    // ---------------------------------------------------------

    /*
    RowMapper for Category
    converts a single row from the "category" table into a category object
    used when we SELECT categories
     */
    private final RowMapper<Category> categoryRowMapper = (rs, rowNum) -> {
        Category c = new Category();
        c.setId(rs.getInt("category_id"));
        c.setName(rs.getString("name"));
        return c;
    };

    /*
    RowMapper for Tag
    converts a single row from the "tag" table into a tag object
    used for both tah list and book-tag join queries
     */
    private final RowMapper<Tag> tagRowMapper = (rs, rowNum) -> {
        Tag t = new Tag();
        t.setId(rs.getInt("tag_id"));
        t.setName(rs.getString("name"));
        return t;
    };

    /*
    RowMapper for book
    It builds the basic Book fields from the "book" table,
    THEN fills the objects by calling helper methods.

    This makes it so that every Book returned from the database
    is an object with Category + Tags
     */
    private final RowMapper<Book> bookRowMapper = (rs, rowNum) -> {
        Book b = new Book();
        b.setId(rs.getInt("book_id"));
        b.setTitle(rs.getString("title"));
        b.setDescription(rs.getString("description"));
        b.setCategoryId(rs.getInt("category_id"));

        // fill the objects
        b.setCategory(getCategoryByBookId(b.getId()));
        b.setTags(getTagsByBookId(b.getId()));

        return b;
    };

    // ---------------------------------------------------------
    // Category queries
    // ---------------------------------------------------------

    // used to populate the <select> dropdown in the add/edit form
    public List<Category> getAllCategories() {
        String sql = "SELECT * FROM category";
        return jdbc.query(sql, categoryRowMapper);
    }

    // given a book ID, returns the Category object for that book
    // used by the Book RowMapper to fill the "category" field in the Book model object
    public Category getCategoryByBookId(int bookId) {
        String sql = """
            SELECT category.category_id, category.name
            FROM category
            JOIN book ON book.category_id = category.category_id
            WHERE book.book_id = ?
        """;
        return jdbc.queryForObject(sql, categoryRowMapper, bookId);
    }

    // ---------------------------------------------------------
    // Tag queries
    // ---------------------------------------------------------

    // Used to populate the checkboxes in the add/edit form
    public List<Tag> getAllTags() {
        String sql = "SELECT * FROM tag";
        return jdbc.query(sql, tagRowMapper);
    }

    // Returns all Tag objects for a given book
    // used by the Book RowMapper to fill the "tags" list in the Book model object
    public List<Tag> getTagsByBookId(int bookId) {
        String sql = """
            SELECT tag.tag_id, tag.name
            FROM tag
            JOIN book_tag ON tag.tag_id = book_tag.tag_id
            WHERE book_tag.book_id = ?
        """;
        return jdbc.query(sql, tagRowMapper, bookId);
    }

    // ---------------------------------------------------------
    // Book CRUD
    // ---------------------------------------------------------

    // returns all books from the database
    // each book gets their Category + Tags fields filled by way of helper methods in the RowMapper
    public List<Book> getAllBooks() {
        String sql = "SELECT * FROM book";
        return jdbc.query(sql, bookRowMapper);
    }

    public Book findBookById(int id) {
        String sql = "SELECT * FROM book WHERE book_id = ?";
        return jdbc.queryForObject(sql, bookRowMapper, id);
    }

    /*
    Inserts a new book into the database.
    1. Insert into "book" table
    2. Get generated book_id
    3. Insert tag relations into book_tag
    4. return the final Book object
     */
    public Book addBook(Book book) {
        String sql = "INSERT INTO book(title, description, category_id) VALUES (?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbc.update(conn -> {
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getDescription());
            ps.setInt(3, book.getCategoryId());
            return ps;
        }, keyHolder);

        int bookId = keyHolder.getKey().intValue();

        // Insert tags into junction table
        addTagsToBook(bookId, book.getTagIds());

        return findBookById(bookId);
    }

    public void updateBook(Book book) {
        String sql = "UPDATE book SET title=?, description=?, category_id=? WHERE book_id=?";

        jdbc.update(sql,
                book.getTitle(),
                book.getDescription(),
                book.getCategoryId(),
                book.getId()
        );

        // Update tags
        deleteTagsForBook(book.getId());
        addTagsToBook(book.getId(), book.getTagIds());
    }

    public void deleteBook(int id) {
        deleteTagsForBook(id);

        String sql = "DELETE FROM book WHERE book_id = ?";
        jdbc.update(sql, id);
    }

    // ---------------------------------------------------------
    // Junction table helpers
    // ---------------------------------------------------------

    /*
    Inserts rows into the book_tag junction table
    Called after inserting a new book or updating an existing one
     */
    private void addTagsToBook(int bookId, List<Integer> tagIds) {
        if (tagIds == null) return;

        String sql = "INSERT INTO book_tag(book_id, tag_id) VALUES (?, ?)";

        for (Integer tagId : tagIds) {
            jdbc.update(sql, bookId, tagId);
        }
    }

    /*
    Deletes all tag relations for a book
    used before updating tags
     */
    private void deleteTagsForBook(int bookId) {
        String sql = "DELETE FROM book_tag WHERE book_id = ?";
        jdbc.update(sql, bookId);
    }

    private void updateTagsForBook(int bookId, List<Integer> tagIds) {
        deleteTagsForBook(bookId);
        addTagsToBook(bookId, tagIds);
    }

}
