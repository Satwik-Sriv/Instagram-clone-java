package com.example.demo.DTOs.requestDTOs;

import lombok.Builder;

@Builder
public record UserRequest(String name, String email, String password) {
}
