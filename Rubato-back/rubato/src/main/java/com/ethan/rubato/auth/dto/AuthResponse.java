package com.ethan.rubato.auth.dto;

public record AuthResponse(
        String token,
        UserResponse user
) {
}
