package com.example.demo.services;

import com.example.demo.DTOs.requestDTOs.UserRequest;
import com.example.demo.DTOs.responseDTOs.UserResponse;
import com.example.demo.entities.User;
import com.example.demo.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@RequiredArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;

    public UserResponse createUser(UserRequest userRequest){
        User user = new User(
                null,
                userRequest.name(),
                passwordEncoder.encode(userRequest.password()),
                userRequest.email()
        );

        userRepository.save(user);

        return new UserResponse(user.getId(), user.getName(), user.getEmail());

    }

    public UserResponse getById(UUID id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return modelMapper.map(user, UserResponse.class);
    }
}
