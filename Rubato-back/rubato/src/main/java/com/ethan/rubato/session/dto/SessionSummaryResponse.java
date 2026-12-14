package com.ethan.rubato.session.dto;

import com.ethan.rubato.session.entity.SessionStatus;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

public record SessionSummaryResponse(
        Long id,
        LocalDate practiceDate,
        Instant startedAt,
        Integer durationSeconds,
        Short focusRating,
        SessionStatus status,
        List<String> pieceTitles,
        boolean reviewPending
) {
}
