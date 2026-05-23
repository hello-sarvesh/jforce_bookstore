package com.jforce.bookstore.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jforce.bookstore.entity.User;
import com.jforce.bookstore.repository.RoleRepository;
import com.jforce.bookstore.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;


    public User saveNewUser(User user){
        user.setRole(roleRepository.getReferenceById(2L)); // USER ROLE
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User savedUser = userRepository.save(user);
        return savedUser;
    }
}
