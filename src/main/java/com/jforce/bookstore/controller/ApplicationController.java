package com.jforce.bookstore.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("")
public class ApplicationController {

    @GetMapping("/")
    public String getIndexPage() {
        return "index";
    }

    @GetMapping("/dashboard")
    public String getDashboardPage(Authentication authentication, Model model) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }

        boolean isAdmin = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(role -> "ADMIN".equals(role) || "ROLE_ADMIN".equals(role));

        model.addAttribute("isAdmin", isAdmin);

        if (isAdmin) {
            return "dashboard/adminDashboard";
        }
        return "dashboard/userDashboard";
    }

    @GetMapping("/admin")
    public String getAdminHome(Authentication authentication) {
        if (!isAdmin(authentication)) {
            return "redirect:/dashboard";
        }
        return "redirect:/admin/catalog";
    }

    @GetMapping("/admin/catalog")
    public String getAdminCatalogPage(Authentication authentication, Model model) {
        if (!isAdmin(authentication)) {
            return "redirect:/dashboard";
        }
        model.addAttribute("isAdmin", true);
        return "admin/catalog";
    }

    @GetMapping("/admin/users")
    public String getAdminUsersPage(Authentication authentication, Model model) {
        if (!isAdmin(authentication)) {
            return "redirect:/dashboard";
        }
        model.addAttribute("isAdmin", true);
        return "admin/users";
    }

    @GetMapping("/admin/inventory")
    public String getAdminInventoryPage(Authentication authentication, Model model) {
        if (!isAdmin(authentication)) {
            return "redirect:/dashboard";
        }
        model.addAttribute("isAdmin", true);
        return "admin/inventory";
    }

    @GetMapping("/admin/reports")
    public String getAdminReportsPage(Authentication authentication, Model model) {
        if (!isAdmin(authentication)) {
            return "redirect:/dashboard";
        }
        model.addAttribute("isAdmin", true);
        return "admin/reports";
    }

    private boolean isAdmin(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }

        return authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(role -> "ADMIN".equals(role) || "ROLE_ADMIN".equals(role));
    }
}
