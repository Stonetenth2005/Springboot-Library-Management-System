package com.example.library.controller;

import com.example.library.model.Author;
import com.example.library.model.Book;
import com.example.library.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
public class LibraryController {

    @Autowired
    private LibraryService libraryService;

    @GetMapping
    public String viewHome(Model model) {
        model.addAttribute("authors", libraryService.getAllAuthors());
        model.addAttribute("books", libraryService.getAllBooks());
        return "list";
    }

    @GetMapping("/add-author")
    public String showAddAuthorForm(Model model) {
        model.addAttribute("author", new Author());
        return "add-author";
    }

    @PostMapping("/add-author")
    public String addAuthor(@ModelAttribute Author author, Model model) {
        try {
            libraryService.saveAuthor(author);
            return "redirect:/";
        } catch (Exception e) {
            model.addAttribute("error", "Error adding author: " + e.getMessage());
            return "add-author";
        }
    }

    @GetMapping("/add-book")
    public String showAddBookForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", libraryService.getAllAuthors());
        return "add-book";
    }

    @PostMapping("/add-book")
    public String addBook(@ModelAttribute Book book, Model model) {
        try {
            libraryService.saveBook(book);
            return "redirect:/";
        } catch (Exception e) {
            model.addAttribute("error", "Error adding book: " + e.getMessage());
            model.addAttribute("authors", libraryService.getAllAuthors());
            return "add-book";
        }
    }

    @GetMapping("/update-author/{id}")
    public String showUpdateAuthorForm(@PathVariable Long id, Model model) {
        Author author = libraryService.getAuthorById(id).orElseThrow();
        model.addAttribute("author", author);
        return "update-author";
    }

    @PostMapping("/update-author/{id}")
    public String updateAuthor(@PathVariable Long id, @ModelAttribute Author author) {
        libraryService.updateAuthor(id, author);
        return "redirect:/";
    }

    @GetMapping("/update-book/{id}")
    public String showUpdateBookForm(@PathVariable Long id, Model model) {
        Book book = libraryService.getBookById(id).orElseThrow();
        model.addAttribute("book", book);
        model.addAttribute("authors", libraryService.getAllAuthors());
        return "update-book";
    }

    @PostMapping("/update-book/{id}")
    public String updateBook(@PathVariable Long id, @ModelAttribute Book book) {
        libraryService.updateBook(id, book);
        return "redirect:/";
    }
}
