package com.jforce.bookstore.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.jforce.bookstore.entity.Book;
import com.jforce.bookstore.repository.BookRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class BookService {

    private final BookRepository bookRepository;

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    public Book saveBook(Book book) {
        if (book.getActive() == null) {
            book.setActive(true);
        }
        if (book.getInventory() == null) {
            book.setInventory(0L);
        }
        return bookRepository.save(book);
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    public List<Book> searchByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Book> searchByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }

    public List<Book> searchByGenre(String genre) {
        return bookRepository.findByGenre(genre);
    }

    public List<Book> getActiveBooks() {
        return bookRepository.findByActiveTrue();
    }

    // Pagination methods for users
    public Page<Book> getActiveBooksPaginated(Pageable pageable) {
        return bookRepository.findByActiveTrue(pageable);
    }

    public Page<Book> searchActiveBooksByTitle(String title, Pageable pageable) {
        return bookRepository.findByTitleContainingIgnoreCaseAndActiveTrue(title, pageable);
    }

    public Page<Book> searchActiveBooksByAuthor(String author, Pageable pageable) {
        return bookRepository.findByAuthorContainingIgnoreCaseAndActiveTrue(author, pageable);
    }

    public Page<Book> searchActiveBooksByGenre(String genre, Pageable pageable) {
        return bookRepository.findByGenreAndActiveTrue(genre, pageable);
    }
}
