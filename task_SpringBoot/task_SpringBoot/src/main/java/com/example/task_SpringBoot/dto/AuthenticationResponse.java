package com.example.task_SpringBoot.dto;

import com.example.task_SpringBoot.enums.UserRole;
import lombok.Data;

@Data
public class AuthenticationResponse {
    private String jwt;
    private Long id;
    private UserRole role;

    public void setJwt(String jwt) {
        this.jwt = jwt;
    }

    public void setId(Long userId) {
        this.id = userId;
    }
    public void setUserRole(UserRole userRole) {
        this.role = userRole;
    }
    public String getJwt() {
        return jwt;
    }
    public Long getId() {
        return id;
    }
    public UserRole getRole() {
        return role;
    }
    public void setRole(UserRole role) {
        this.role = role;
    }

}
