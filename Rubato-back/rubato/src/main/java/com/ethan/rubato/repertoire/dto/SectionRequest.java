package com.ethan.rubato.repertoire.dto;

import com.ethan.rubato.repertoire.entity.SectionStatus;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record SectionRequest(
        @NotBlank @Size(max = 100) String name,
        @Positive Integer barStart,
        @Positive Integer barEnd,
        @Min(20) @Max(300) Short targetTempo,
        @Min(20) @Max(300) Short currentTempo,
        @NotNull SectionStatus status
) {
}
