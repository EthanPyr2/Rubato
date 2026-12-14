package com.ethan.rubato.session.dto;

import com.ethan.rubato.repertoire.entity.SectionStatus;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record SessionSectionRequest(
        @NotNull Long sectionId,
        @NotNull @PositiveOrZero Integer secondsSpent,
        @Min(20) @Max(300) Short tempoReached,
        SectionStatus statusAfter
) {
}
