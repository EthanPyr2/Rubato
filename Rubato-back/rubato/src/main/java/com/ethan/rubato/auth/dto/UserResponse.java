package com.ethan.rubato.auth.dto;

public record UserResponse(
        Long id,
        String email,
        String username,
        String timezone,
        Integer weeklyGoalMinutes
) {
}
