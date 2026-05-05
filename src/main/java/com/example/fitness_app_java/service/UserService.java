package com.example.fitness_app_java.service;

import com.example.fitness_app_java.dto.LoginRequest;
import com.example.fitness_app_java.dto.RegisterRequest;
import com.example.fitness_app_java.dto.RegisterResponse;
import com.example.fitness_app_java.model.User;
import com.example.fitness_app_java.model.UserRole;
import com.example.fitness_app_java.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public RegisterResponse register(RegisterRequest registerRequest) {
        User user = User.builder()
                .email(registerRequest.getEmail())
                .firstName(registerRequest.getFirstName())
                .lastName(registerRequest.getLastName())
                .role(registerRequest.getRole() != null ? registerRequest.getRole(): UserRole.USER)
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .build();

        return mapToResponse(userRepository.save(user));
    }

    public RegisterResponse mapToResponse(User user){
        RegisterResponse response = new RegisterResponse();
        response.setId(user.getId());
        response.setEmail(user.getEmail());
        response.setPassword(user.getPassword());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setCreatedAt(user.getCreatedAt());
        response.setUpdatedAt(user.getUpdatedAt());
        response.setRole(user.getRole());

        return response;
    }


    public User authenticate(LoginRequest loginRequest) {
        User user = userRepository.findByEmail(loginRequest.getEmail());
        if (user == null)
            throw new RuntimeException("Invalid Credentials");

        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid Credentials");
        }

        return user;
    }
}
