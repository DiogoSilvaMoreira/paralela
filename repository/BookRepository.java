package com.example.bookservice.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bookservice.api.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
}