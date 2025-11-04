package com.example.task_SpringBoot.services.jwt.auth;

import com.example.task_SpringBoot.dto.SignUpRequest;
import com.example.task_SpringBoot.dto.UserDto;

public interface AuthService {
    UserDto signupUser(SignUpRequest signUpRequest);
    boolean hasUserWithEmail(String email);
}
