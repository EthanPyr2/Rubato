package com.ethan.rubato.repertoire.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record PieceRequest(
        @NotNull Long composerId,
        @NotNull Long instrumentId,
        @NotBlank @Size(max = 200) String title,
        @Size(max = 50) String catalogueRef,
        @Min(1) @Max(5) Short difficulty,
        LocalDate goalDate
) {
}
