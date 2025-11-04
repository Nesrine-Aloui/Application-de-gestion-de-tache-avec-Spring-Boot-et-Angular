package com.example.task_SpringBoot.services.jwt.auth;

import com.example.task_SpringBoot.dto.SignUpRequest;
import com.example.task_SpringBoot.dto.UserDto;
import com.example.task_SpringBoot.entites.User;
import com.example.task_SpringBoot.enums.UserRole;
import com.example.task_SpringBoot.repositories.UserRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service

public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    public AuthServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    @PostConstruct
    public void createAnAdminAccount(){
       Optional<User> optionalUser= userRepository.findFirstByRole(UserRole.ADMIN);
       if(optionalUser.isEmpty()){
            User user = new User();
            user.setName("admin");
            user.setEmail("admin@gmail.com");
            user.setPassword(new BCryptPasswordEncoder().encode("admin"));
            user.setUserRole(UserRole.ADMIN);
            userRepository.save(user);
           System.out.println("Admin account created successfully");
       }else{
           System.out.println("Admin account already exists");
       }
    }

    @Override
    public UserDto signupUser(SignUpRequest signUpRequest) {
        User user = new User();
        user.setName(signUpRequest.getName());
        user.setEmail(signUpRequest.getEmail());
        user.setPassword(new BCryptPasswordEncoder().encode(signUpRequest.getPassword()));
        user.setUserRole(UserRole.EMPLOYEE);
        User createdUser=  userRepository.save(user);
        return createdUser.getUserDto();
    }

    @Override
    public boolean hasUserWithEmail(String email) {

        return userRepository.findFirstByEmail(email).isPresent();
    }
}
