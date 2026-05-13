package com.code.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.code.entity.User;


public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);
}
