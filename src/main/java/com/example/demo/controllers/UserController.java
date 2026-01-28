package com.example.demo.controllers;

import com.example.demo.DTOs.requestDTOs.UserRequest;
import com.example.demo.DTOs.responseDTOs.UserResponse;
import com.example.demo.security.SecurityUser;
import com.example.demo.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserResponse create(@RequestBody UserRequest userRequest){
        return userService.createUser(userRequest);
    }

    @GetMapping("/{id}")
    public UserResponse get(@PathVariable UUID id){
        return userService.getById(id);
    }

    @GetMapping()
    public ResponseEntity<UserResponse> getUserDetails(@AuthenticationPrincipal SecurityUser userDetails) {
        UserResponse response = new UserResponse(
                userDetails.getId(),
                userDetails.getUsername(),
                userDetails.getEmail()
        );

        return ResponseEntity.ok(response);
    }
}
