package com.example.bookapi.repository;

import com.example.bookapi.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    // No custom methods needed - inherit all CRUD operations from JpaRepository
    // Inherited methods: save(), findAll(), findById(), deleteById(), existsById()
}
