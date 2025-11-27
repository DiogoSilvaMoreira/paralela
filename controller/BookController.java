package com.example.bookservice.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.bookservice.api.entity.Book;
import com.example.bookservice.api.service.BookService;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService service;

    @Autowired
    public BookController(BookService service) {
        this.service = service;
    }

    @PostMapping
    public Book create(@RequestBody Book book) {
        return service.createBook(book);
    }

    @GetMapping
    public List<Book> findAll() {
        return service.getAllBooks();
    }

    @GetMapping("/{id}")
    public Book findById(@PathVariable Long id) {
        return service.getBookById(id)
                .orElseThrow(() -> new RuntimeException("Book not found: " + id));
    }

    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @RequestBody Book book) {
        return service.updateBook(id, book);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteBook(id);
        return "Book deleted successfully!";
    }
}