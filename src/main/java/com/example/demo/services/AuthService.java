package com.example.demo.services;

import com.example.demo.DTOs.requestDTOs.UserRequest;
import com.example.demo.entities.User;
import com.example.demo.repositories.UserRepository;
import com.example.demo.security.SecurityUser;
import com.example.demo.security.jwt.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public String register(UserRequest userRequest){
        if (userRepository.existsByEmail(userRequest.email()))
            throw new RuntimeException("Email already taken");

        User user = new User();
        user.setName(userRequest.name());
        user.setEmail(userRequest.email());
        user.setPassword(passwordEncoder.encode(userRequest.password()));

        userRepository.save(user);

        SecurityUser principal = new SecurityUser(user);
        return jwtService.generateToken(principal);
    }
}
