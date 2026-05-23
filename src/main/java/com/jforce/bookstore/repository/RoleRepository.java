package com.jforce.bookstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jforce.bookstore.entity.Role;

public interface RoleRepository extends JpaRepository<Role,Long> {

}
