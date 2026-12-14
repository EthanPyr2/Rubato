package com.ethan.rubato.stats.dto;

import java.time.LocalDate;

public record WeeklyMinutesResponse(
        LocalDate weekStart,
        int minutes
) {
}
