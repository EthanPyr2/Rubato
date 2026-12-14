package com.ethan.rubato.repertoire.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ComposerRequest(
        @NotBlank @Size(max = 100) String name,
        @Size(max = 50) String period
) {
}
