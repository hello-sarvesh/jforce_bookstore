package com.jforce.bookstore.repository;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.jforce.bookstore.entity.User;

public interface UserRepository extends JpaRepository<User,Long> {

     Optional<User> findByUsernameOrEmail(String username, String email);
     Optional<User> findByUsername(String username);
     Optional<User> findByEmail(String email);
     
     // Pagination and search methods
     Page<User> findAll(Pageable pageable);
     Page<User> findByUsernameContainingIgnoreCase(String username, Pageable pageable);
     Page<User> findByEmailContainingIgnoreCase(String email, Pageable pageable);
     Page<User> findByFullnameContainingIgnoreCase(String fullname, Pageable pageable);
}
