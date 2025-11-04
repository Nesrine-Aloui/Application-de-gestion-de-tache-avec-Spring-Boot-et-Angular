package com.example.task_SpringBoot.dto;

import com.example.task_SpringBoot.enums.UserRole;

public class UserDto {
    private Long id;
    private String name;
    private String email;
    private String password;
    private UserRole role;

    // Getters (manquants)
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public UserRole getRole() { return role; }

    // Setters (déjà présents)
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public void setRole(UserRole role) { this.role = role; }
}