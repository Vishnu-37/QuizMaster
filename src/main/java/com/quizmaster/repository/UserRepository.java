package com.quizmaster.repository;

import com.quizmaster.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Find User Using Email
    Optional<User> findByEmail(String email);

    // Check Whether Email Already Exists
    boolean existsByEmail(String email);

}