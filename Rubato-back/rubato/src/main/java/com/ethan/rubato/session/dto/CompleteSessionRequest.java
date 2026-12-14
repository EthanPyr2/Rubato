package com.ethan.rubato.session.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.List;

public record CompleteSessionRequest(
        @NotNull @PositiveOrZero Integer durationSeconds,
        @Min(1) @Max(5) Short focusRating,
        String notesMd,
        @NotEmpty List<@Valid SessionSectionRequest> sections
) {
}
