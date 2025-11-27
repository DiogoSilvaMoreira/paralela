package com.example.bookservice.api.service;

import com.example.bookservice.api.dto.SystemEvent;
import com.example.bookservice.api.entity.Book;
import com.example.bookservice.api.producer.EventProducer;
import com.example.bookservice.api.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository repository;
    private final EventProducer eventProducer;
    private static final String SERVICE_NAME = "book-service";

    public BookService(BookRepository repository, EventProducer eventProducer) {
        this.repository = repository;
        this.eventProducer = eventProducer;
    }

    private void publish(String type, String details, Object payload) {
        SystemEvent event = SystemEvent.builder()
                .service(SERVICE_NAME)
                .eventType(type)
                .timestamp(LocalDateTime.now().toString())
                .details(details)
                .payload(payload)
                .build();
        eventProducer.sendEvent(event);
    }

    public Book createBook(Book book) {
        Book saved = repository.save(book);
        publish("CREATED", "Book created successfully with ID " + saved.getId(), saved);
        return saved;
    }

    public List<Book> getAllBooks() {
        List<Book> books = repository.findAll();
        publish("RETRIEVED_ALL", "Fetched all books list", "Count: " + books.size());
        return books;
    }

    public Optional<Book> getBookById(Long id) {
        Optional<Book> book = repository.findById(id);
        if(book.isPresent()) {
            publish("RETRIEVED", "Book fetched by ID " + id, book.get());
        } else {
            publish("RETRIEVED_FAIL", "Attempt to fetch non-existent book ID " + id, "ID: " + id);
        }
        return book;
    }

    public Book updateBook(Long id, Book updatedBook) {
        return repository.findById(id)
                .map(book -> {
                    book.setName(updatedBook.getName());
                    book.setDescription(updatedBook.getDescription());
                    book.setPrice(updatedBook.getPrice());
                    Book saved = repository.save(book);

                    publish("UPDATED", "Book updated successfully", saved);
                    return saved;
                })
                .orElseThrow(() -> {
                    publish("UPDATE_FAIL", "Failed to update, Book ID not found", "ID: " + id);
                    return new RuntimeException("Book not found: " + id);
                });
    }

    public void deleteBook(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            publish("DELETED", "Book deleted successfully", "ID: " + id);
        } else {
            publish("DELETE_FAIL", "Failed to delete, Book ID not found", "ID: " + id);
            throw new RuntimeException("Book not found: " + id);
        }
    }
}