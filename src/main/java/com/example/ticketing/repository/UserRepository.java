package com.example.ticketing.repository;

import com.example.ticketing.entities.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByLoginName(String loginName);

    boolean existsByLoginName(String loginName);

    boolean existsByEmail(String email);
    // login
}