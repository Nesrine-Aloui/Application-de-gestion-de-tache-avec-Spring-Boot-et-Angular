package com.example.task_SpringBoot.controller.auth;
import com.example.task_SpringBoot.dto.AuthenticationResponse;
import com.example.task_SpringBoot.dto.AutheticationRequest;
import com.example.task_SpringBoot.dto.SignUpRequest;
import com.example.task_SpringBoot.dto.UserDto;
import com.example.task_SpringBoot.entites.User;
import com.example.task_SpringBoot.enums.UserRole;
import com.example.task_SpringBoot.repositories.UserRepository;
import com.example.task_SpringBoot.services.jwt.UserService;
import com.example.task_SpringBoot.services.jwt.auth.AuthService;
import com.example.task_SpringBoot.utils.JwtUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "true")
public class AuthController {
    private final AuthService authService;
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final UserService userService;
    private final AuthenticationManager authenticationManager;

    public AuthController(AuthService authService, UserRepository userRepository, JwtUtil jwtUtil, UserService userService, AuthenticationManager authenticationManager) {
        this.authService = authService;
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
        this.userService = userService;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping(value = "/signup", produces = "application/json")
    public ResponseEntity<?> signupUser(@RequestBody SignUpRequest signUpRequest) {
        if (authService.hasUserWithEmail(signUpRequest.getEmail())) {
            Map<String, Object> error = new HashMap<>();
            error.put("message", "User already exists with this email");
            return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(error);
        }

        UserDto createdUserDto = authService.signupUser(signUpRequest);
        if (createdUserDto == null) {
            Map<String, Object> error = new HashMap<>();
            error.put("message", "User not created");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .contentType(MediaType.APPLICATION_JSON)
                .body(createdUserDto);
    }

    @PostMapping(value = "/login", produces = "application/json")
    public ResponseEntity<?> login(@RequestBody AutheticationRequest autheticationRequest) {
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                    autheticationRequest.getEmail(), autheticationRequest.getPassword()));

            final UserDetails userDetails = userService.userDetailsService().loadUserByUsername(autheticationRequest.getEmail());
            Optional<User> optionalUser = userRepository.findFirstByEmail(autheticationRequest.getEmail());
            final String jwtToken = jwtUtil.generateToken(userDetails);

            AuthenticationResponse authenticationResponse = new AuthenticationResponse();
            if (optionalUser.isPresent()) {
                authenticationResponse.setJwt(jwtToken);
                authenticationResponse.setId(optionalUser.get().getId());
                authenticationResponse.setRole(optionalUser.get().getRole());
            }

            return ResponseEntity.ok(authenticationResponse);
        } catch (BadCredentialsException e) {
            Map<String, Object> error = new HashMap<>();
            error.put("message", "Incorrect username or password");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, Object> error = new HashMap<>();
            error.put("message", "Login failed: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @GetMapping(value = "/testUserDto", produces = "application/json")
    public UserDto testUserDto() {
        UserDto user = new UserDto();
        user.setId(1L);
        user.setName("Test User");
        user.setEmail("test@example.com");
        user.setPassword("secret");
        user.setRole(UserRole.EMPLOYEE); // adapte selon ton enum
        return user;
    }
}