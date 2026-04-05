package com.studyhub.backend.repository;

import com.studyhub.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

// Repository = database interface
public interface UserRepository extends JpaRepository<User, UUID> {
    // Spring infers the query from the method name
    Boolean existsUserByEmail(String email);

    // For login and current user
    Optional<User> findUserByEmail(String email);
}
