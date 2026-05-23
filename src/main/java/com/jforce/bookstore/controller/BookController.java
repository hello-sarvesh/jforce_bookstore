package com.jforce.bookstore.controller;

import java.util.Optional;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.jforce.bookstore.entity.Book;
import com.jforce.bookstore.service.BookService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
@RequestMapping("/admin/books")
public class BookController {

    private final BookService bookService;

    @GetMapping
    public String listBooks(Model model, Authentication authentication) {
        if (!isAdmin(authentication)) {
            return "redirect:/dashboard";
        }
        model.addAttribute("books", bookService.getAllBooks());
        model.addAttribute("isAdmin", true);
        return "admin/books/book-list";
    }

    @GetMapping("/new")
    public String showAddBookForm(Model model, Authentication authentication) {
        if (!isAdmin(authentication)) {
            return "redirect:/dashboard";
        }
        model.addAttribute("book", new Book());
        model.addAttribute("isAdmin", true);
        return "admin/books/book-form";
    }

    @PostMapping("/save")
    public String saveBook(Book book, Authentication authentication) {
        if (!isAdmin(authentication)) {
            return "redirect:/dashboard";
        }
        bookService.saveBook(book);
        return "redirect:/admin/books";
    }

    @GetMapping("/{id}/edit")
    public String showEditBookForm(@PathVariable Long id, Model model, Authentication authentication) {
        if (!isAdmin(authentication)) {
            return "redirect:/dashboard";
        }
        Optional<Book> book = bookService.getBookById(id);
        if (book.isPresent()) {
            model.addAttribute("book", book.get());
            model.addAttribute("isAdmin", true);
            return "admin/books/book-form";
        }
        return "redirect:/admin/books";
    }

    @GetMapping("/{id}/delete")
    public String deleteBook(@PathVariable Long id, Authentication authentication) {
        if (!isAdmin(authentication)) {
            return "redirect:/dashboard";
        }
        bookService.deleteBook(id);
        return "redirect:/admin/books";
    }

    @GetMapping("/search")
    public String searchBooks(@RequestParam(required = false) String keyword, 
                             @RequestParam(required = false) String searchType,
                             Model model, Authentication authentication) {
        if (!isAdmin(authentication)) {
            return "redirect:/dashboard";
        }
        
        if (keyword != null && !keyword.isEmpty()) {
            if ("author".equals(searchType)) {
                model.addAttribute("books", bookService.searchByAuthor(keyword));
            } else if ("genre".equals(searchType)) {
                model.addAttribute("books", bookService.searchByGenre(keyword));
            } else {
                model.addAttribute("books", bookService.searchByTitle(keyword));
            }
        } else {
            model.addAttribute("books", bookService.getAllBooks());
        }
        
        model.addAttribute("isAdmin", true);
        model.addAttribute("keyword", keyword);
        model.addAttribute("searchType", searchType);
        return "admin/books/book-list";
    }

    private boolean isAdmin(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }
        return authentication.getAuthorities().stream()
                .map(auth -> auth.getAuthority())
                .anyMatch(role -> "ADMIN".equals(role) || "ROLE_ADMIN".equals(role));
    }
}
