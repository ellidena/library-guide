package com.libraryguide.controller;

import com.libraryguide.model.Book;
import com.libraryguide.service.LibraryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class LibraryController {

    private final LibraryService service;

    public LibraryController(LibraryService service) {
        this.service = service;
    }

    // -------------------------
    // LIST (DB version)
    // -------------------------

    @GetMapping("/list")
    public String listBooksFromDB(Model model) {
        model.addAttribute("books", service.getAllBooks());
        return "bookListFromDB";
    }

    // -------------------------
    // FIND BY ID
    // -------------------------

    @GetMapping("/{id}")
    public String findBookById(@PathVariable int id, Model model) {
        model.addAttribute("book", service.findBookById(id));
        return "findBookByIdFromDB";
    }

    // -------------------------
    // SHOW TAGS (for one book, given its id)
    // -------------------------

    @GetMapping("/{id}/tags")
    public String showTags(@PathVariable int id, Model model) {
        model.addAttribute("book", service.findBookById(id));
        return "tagsFromDB";
    }

    // -------------------------
    // ADD FORM
    // -------------------------
    /*
    Shows the form for adding a new book.
    provides:
        - empty Book object for form binding
        - list of categories for <select>
        - list of tags for checkboxes
     */
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("categories", service.getAllCategories());
        model.addAttribute("tags", service.getAllTags());
        return "addBookWithDB";
    }

    // -------------------------
    // ADD HANDLER
    // -------------------------

    @PostMapping("/save")
    public String saveBook(@ModelAttribute Book book) {
        service.addBook(book);
        return "redirect:/books/list";
    }

    // -------------------------
    // EDIT FORM
    // -------------------------

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable int id, Model model) {
        model.addAttribute("book", service.findBookById(id));
        model.addAttribute("categories", service.getAllCategories());
        model.addAttribute("tags", service.getAllTags());
        return "editBookInDB";
    }


    // -------------------------
    // UPDATE HANDLER
    // -------------------------

    @PostMapping("/update")
    public String updateBook(@ModelAttribute Book book) {
        service.updateBook(book);
        return "redirect:/books/list";
    }

    // -------------------------
    // DELETE
    // -------------------------

    @PostMapping("/delete/{id}")
    public String deleteBook(@PathVariable int id) {
        service.deleteBook(id);
        return "redirect:/books/list";
    }

}
