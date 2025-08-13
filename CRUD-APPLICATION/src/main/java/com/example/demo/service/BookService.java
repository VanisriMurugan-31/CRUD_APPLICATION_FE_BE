package com.example.demo.service;

import com.example.demo.model.Book;
import com.example.demo.repository.BooksRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BooksRepository booksRepository;

    // Save a book
    public Book saveBook(Book book) {
        return booksRepository.save(book);
    }

    // Get all books
    public List<Book> getAllBooks() {
        return booksRepository.findAll();
    }

    // Get book by ID
    public Optional<Book> getBookById(Long id) {
        return booksRepository.findById(id);
    }

    // Update book
    public Book updateBook(Long id, Book book) {
        book.setId(id);
        return booksRepository.save(book);
    }

    // Delete book
    public void deleteBook(Long id) {
        booksRepository.deleteById(id);
    }

    // Filter books by author and/or genre
    public List<Book> filterBooks(String author, String genre) {
        if (author != null && !author.isEmpty() && genre != null && !genre.isEmpty()) {
            return booksRepository.findByAuthorContainingIgnoreCaseAndGenreContainingIgnoreCase(author, genre);
        } else if (author != null && !author.isEmpty()) {
            return booksRepository.findByAuthorContainingIgnoreCase(author);
        } else if (genre != null && !genre.isEmpty()) {
            return booksRepository.findByGenreContainingIgnoreCase(genre);
        } else {
            return booksRepository.findAll();
        }
    }
}
