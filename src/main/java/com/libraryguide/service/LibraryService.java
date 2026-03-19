package com.libraryguide.service;

import com.libraryguide.model.Book;
import com.libraryguide.model.Category;
import com.libraryguide.model.Tag;
import com.libraryguide.repository.LibraryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibraryService {

    private final LibraryRepository repository;

    public LibraryService(LibraryRepository repository) {
        this.repository = repository;
    }

    // -------------------------
    // Book CRUD
    // -------------------------

    public List<Book> getAllBooks() {
        return repository.getAllBooks();
    }

    public Book findBookById(int id) {
        return repository.findBookById(id);
    }

    public Book addBook(Book book) {
        return repository.addBook(book);
    }

    public void updateBook(Book book) {
        repository.updateBook(book);
    }

    public void deleteBook(int id) {
        repository.deleteBook(id);
    }

    // -------------------------
    // Category + Tag helpers
    // -------------------------

    public List<Category> getAllCategories() {
        return repository.getAllCategories();
    }

    public List<Tag> getAllTags() {
        return repository.getAllTags();
    }

}
