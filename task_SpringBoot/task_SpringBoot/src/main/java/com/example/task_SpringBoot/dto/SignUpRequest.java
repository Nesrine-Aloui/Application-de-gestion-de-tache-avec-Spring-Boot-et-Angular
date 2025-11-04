package com.example.task_SpringBoot.dto;

import lombok.Data;

@Data
public class SignUpRequest {
    private String name;
    private String email;
    private String password;

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }
    public String getPassword() {
        return password;
    }

}
