package com.jforce.bookstore.security;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

import com.jforce.bookstore.entity.User;
import com.jforce.bookstore.service.UserService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.PostMapping;


@RequiredArgsConstructor
@Controller
public class AuthController {

    private final UserService userService;

    @GetMapping("/login")
    public String getLoginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String getRegistrationPage(Model model) {
         model.addAttribute("user",new User());
        return "register";
    }
    
    @PostMapping("/register")
    public String postSaveRegistration(@ModelAttribute User newUser, Model model) {
        userService.saveNewUser(newUser);
        return "redirect:/login";
    }
}
