package com.example.thuchanhss13.service.impl;

import com.example.thuchanhss13.entity.Book;
import com.example.thuchanhss13.exception.BookNotFoundException;
import com.example.thuchanhss13.repository.BookRepository;
import com.example.thuchanhss13.service.BookService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    @Override
    public List<Book> getAllBooks() {

        log.debug("Get all books");

        List<Book> books = bookRepository.findAll();

        log.info("Found {} books", books.size());

        return books;
    }

    @Override
    public Book getBookById(Long id) {

        log.debug("Get book by id: {}", id);

        return bookRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Book not found with id: {}", id);
                    return new BookNotFoundException("Book not found with id: " + id);
                });
    }

    @Override
    public Book createBook(Book book) {

        log.debug("Create book: {}", book);

        Book savedBook = bookRepository.save(book);

        log.info("Book created successfully");

        return savedBook;
    }

    @Override
    public Book updateBook(Long id, Book book) {

        Book existingBook = getBookById(id);

        existingBook.setTitle(book.getTitle());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setCategory(book.getCategory());
        existingBook.setQuantity(book.getQuantity());

        log.info("Book updated successfully");

        return bookRepository.save(existingBook);
    }

    @Override
    public Book patchBook(Long id, Map<String, Object> updates) {

        Book existingBook = getBookById(id);

        if (updates.containsKey("title")) {
            existingBook.setTitle((String) updates.get("title"));
        }

        if (updates.containsKey("author")) {
            existingBook.setAuthor((String) updates.get("author"));
        }

        if (updates.containsKey("category")) {
            existingBook.setCategory((String) updates.get("category"));
        }

        if (updates.containsKey("quantity")) {
            existingBook.setQuantity((Integer) updates.get("quantity"));
        }

        log.info("Book patched successfully");

        return bookRepository.save(existingBook);
    }

    @Override
    public void deleteBook(Long id) {

        Book existingBook = getBookById(id);

        bookRepository.delete(existingBook);

        log.info("Book deleted successfully");
    }
}
