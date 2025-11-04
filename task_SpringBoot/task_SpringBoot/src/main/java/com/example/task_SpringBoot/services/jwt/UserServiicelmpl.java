package com.example.task_SpringBoot.services.jwt;

import com.example.task_SpringBoot.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserServiicelmpl implements UserService {
    private final UserRepository userRepository;
    public UserServiicelmpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    @Override
    public UserDetailsService userDetailsService() {
        return new UserDetailsService() {
            @Override
            public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
                return userRepository.findFirstByEmail(username).orElseThrow(()->new UsernameNotFoundException("User not found") );
            }
        };
    }
}
