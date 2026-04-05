package com.studyhub.backend.repository;

import com.studyhub.backend.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository  extends JpaRepository<Role, Integer> {
    // At register to give USER role for the new user
    Optional<Role> findRoleByName(String name);
}
