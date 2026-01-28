package com.example.demo.controllers;

import com.example.demo.DTOs.requestDTOs.UserRequest;
import com.example.demo.DTOs.responseDTOs.UserResponse;
import com.example.demo.security.SecurityUser;
import com.example.demo.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserRequest userRequest){
        String token = authService.register(userRequest);

        ResponseCookie cookie = ResponseCookie.from("token", token)
                .httpOnly(false)
                .path("/")
                .sameSite("Strict")
                .maxAge(3600)
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body("Registered and logged in");
    }

}
