package com.ethan.rubato.stats.dto;

import java.time.LocalDate;

public record TempoPointResponse(
        LocalDate practiceDate,
        Short tempoReached
) {
}
