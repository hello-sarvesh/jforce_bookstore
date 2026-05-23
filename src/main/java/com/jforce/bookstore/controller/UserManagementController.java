package com.jforce.bookstore.controller;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.jforce.bookstore.entity.Role;
import com.jforce.bookstore.entity.User;
import com.jforce.bookstore.repository.RoleRepository;
import com.jforce.bookstore.service.UserService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
@RequestMapping("/admin/user-management")
public class UserManagementController {

    private final UserService userService;
    private final RoleRepository roleRepository;

    @GetMapping
    public String listUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String searchType,
            Authentication authentication,
            Model model) {
        
        if (!isAdmin(authentication)) {
            return "redirect:/dashboard";
        }

        Pageable pageable = PageRequest.of(page, 10);
        Page<User> usersPage;

        if (keyword != null && !keyword.isEmpty()) {
            if ("email".equals(searchType)) {
                usersPage = userService.searchByEmail(keyword, pageable);
            } else if ("fullname".equals(searchType)) {
                usersPage = userService.searchByFullname(keyword, pageable);
            } else {
                usersPage = userService.searchByUsername(keyword, pageable);
            }
            model.addAttribute("keyword", keyword);
            model.addAttribute("searchType", searchType);
        } else {
            usersPage = userService.getUsersPaginated(pageable);
        }

        model.addAttribute("usersPage", usersPage);
        model.addAttribute("users", usersPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", usersPage.getTotalPages());
        model.addAttribute("isAdmin", true);

        return "admin/user-management/user-list";
    }

    @GetMapping("/new")
    public String showAddUserForm(Authentication authentication, Model model) {
        if (!isAdmin(authentication)) {
            return "redirect:/dashboard";
        }
        model.addAttribute("user", new User());
        model.addAttribute("roles", roleRepository.findAll());
        model.addAttribute("isAdmin", true);
        return "admin/user-management/user-form";
    }

    @PostMapping("/save")
    public String saveUser(User user, Authentication authentication) {
        if (!isAdmin(authentication)) {
            return "redirect:/dashboard";
        }

        // Set default role if not selected
        if (user.getRole() == null || user.getRole().getId() == null) {
            user.setRole(roleRepository.getReferenceById(2L)); // Default to USER role
        }

        userService.saveUser(user);
        return "redirect:/admin/user-management";
    }

    @GetMapping("/{id}/edit")
    public String showEditUserForm(
            @PathVariable Long id,
            Authentication authentication,
            Model model) {
        
        if (!isAdmin(authentication)) {
            return "redirect:/dashboard";
        }

        Optional<User> user = userService.getUserById(id);
        if (user.isPresent()) {
            model.addAttribute("user", user.get());
            model.addAttribute("roles", roleRepository.findAll());
            model.addAttribute("isAdmin", true);
            return "admin/user-management/user-form";
        }
        return "redirect:/admin/user-management";
    }

    @GetMapping("/{id}/delete")
    public String deleteUser(
            @PathVariable Long id,
            Authentication authentication) {
        
        if (!isAdmin(authentication)) {
            return "redirect:/dashboard";
        }

        userService.deleteUser(id);
        return "redirect:/admin/user-management";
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
