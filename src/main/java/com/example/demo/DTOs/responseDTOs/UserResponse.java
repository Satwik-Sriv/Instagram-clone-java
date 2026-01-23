package com.example.demo.DTOs.responseDTOs;

import lombok.Builder;

import java.util.UUID;

@Builder
public record UserResponse(
        UUID id,
        String name,
        String email
) {
}
