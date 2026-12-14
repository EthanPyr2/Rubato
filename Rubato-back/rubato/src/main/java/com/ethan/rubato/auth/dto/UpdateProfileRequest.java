package com.ethan.rubato.auth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record UpdateProfileRequest(
        @NotBlank @Size(max = 50) String username,
        @NotBlank @Size(max = 50) String timezone,
        @Positive Integer weeklyGoalMinutes
) {
}
