package com.example.thuchanhss13.repository;

import com.example.thuchanhss13.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
