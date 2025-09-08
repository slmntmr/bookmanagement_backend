package com.example.bookmanagement.repository;

import com.example.bookmanagement.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository → CRUD (Create, Read, Update, Delete) işlemlerini otomatik sağlar
public interface BookRepository extends JpaRepository<Book, Long> {
}
