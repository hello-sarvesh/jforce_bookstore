package com.jforce.bookstore.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.jforce.bookstore.entity.Book;
import com.jforce.bookstore.service.BookService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
@RequestMapping("/user")
public class UserController {

    private final BookService bookService;

    @GetMapping("/books")
    public String browseBooks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String searchType,
            Authentication authentication,
            Model model) {
        
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }

        // Create pageable with 6 books per page
        Pageable pageable = PageRequest.of(page, 6, Sort.by("id").descending());
        Page<Book> booksPage;

        // Perform search or get all active books
        if (keyword != null && !keyword.isEmpty()) {
            if ("author".equals(searchType)) {
                booksPage = bookService.searchActiveBooksByAuthor(keyword, pageable);
            } else if ("genre".equals(searchType)) {
                booksPage = bookService.searchActiveBooksByGenre(keyword, pageable);
            } else {
                booksPage = bookService.searchActiveBooksByTitle(keyword, pageable);
            }
            model.addAttribute("keyword", keyword);
            model.addAttribute("searchType", searchType);
        } else {
            booksPage = bookService.getActiveBooksPaginated(pageable);
        }

        model.addAttribute("booksPage", booksPage);
        model.addAttribute("books", booksPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", booksPage.getTotalPages());
        model.addAttribute("isAdmin", false);

        return "user/books";
    }

    @GetMapping("/account")
    public String myAccount(Authentication authentication, Model model) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }
        model.addAttribute("isAdmin", false);
        return "user/account";
    }

    @GetMapping("/orders")
    public String myOrders(Authentication authentication, Model model) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }
        model.addAttribute("isAdmin", false);
        return "user/orders";
    }

    @GetMapping("/wishlist")
    public String myWishlist(Authentication authentication, Model model) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }
        model.addAttribute("isAdmin", false);
        return "user/wishlist";
    }
}
