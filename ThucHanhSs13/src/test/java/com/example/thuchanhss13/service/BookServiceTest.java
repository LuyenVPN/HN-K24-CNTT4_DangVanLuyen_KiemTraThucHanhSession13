package com.example.thuchanhss13.service;

import com.example.thuchanhss13.entity.Book;
import com.example.thuchanhss13.exception.BookNotFoundException;
import com.example.thuchanhss13.repository.BookRepository;
import com.example.thuchanhss13.service.impl.BookServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookServiceImpl bookService;

    @Test
    void getAllBooks_returnList() {

        when(bookRepository.findAll())
                .thenReturn(List.of(
                        new Book(),
                        new Book()
                ));

        List<Book> books = bookService.getAllBooks();

        assertEquals(2, books.size());
    }

    @Test
    void getBookById_found() {

        Book book = new Book(
                1L,
                "Java",
                "Author",
                "IT",
                10
        );

        when(bookRepository.findById(1L))
                .thenReturn(Optional.of(book));

        Book result = bookService.getBookById(1L);

        assertEquals("Java", result.getTitle());
    }

    @Test
    void getBookById_notFound() {

        when(bookRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                BookNotFoundException.class,
                () -> bookService.getBookById(1L)
        );
    }

    @Test
    void createBook_success() {

        Book book = new Book();

        when(bookRepository.save(book))
                .thenReturn(book);

        Book result = bookService.createBook(book);

        assertNotNull(result);

        verify(bookRepository, times(1))
                .save(book);
    }

    @Test
    void deleteBook_notFound() {

        when(bookRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                BookNotFoundException.class,
                () -> bookService.deleteBook(1L)
        );

        verify(bookRepository, never())
                .delete(any());
    }
}