package com.example.task_SpringBoot.repositories;

import com.example.task_SpringBoot.entites.User;
import com.example.task_SpringBoot.enums.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findFirstByEmail(String username);
    Optional<User> findFirstByRole(UserRole userRole);
    Optional<User> findByEmail(String email);

}
