package com.jforce.bookstore.repository;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jforce.bookstore.entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByTitleContainingIgnoreCase(String title);
    List<Book> findByAuthorContainingIgnoreCase(String author);
    List<Book> findByGenre(String genre);
    List<Book> findByActiveTrue();
    
    // Pagination support
    Page<Book> findByActiveTrue(Pageable pageable);
    Page<Book> findByTitleContainingIgnoreCaseAndActiveTrue(String title, Pageable pageable);
    Page<Book> findByAuthorContainingIgnoreCaseAndActiveTrue(String author, Pageable pageable);
    Page<Book> findByGenreAndActiveTrue(String genre, Pageable pageable);
}
