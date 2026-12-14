package com.ethan.rubato.session.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record UpdateSessionRequest(
        @Min(1) @Max(5) Short focusRating,
        String notesMd
) {
}
