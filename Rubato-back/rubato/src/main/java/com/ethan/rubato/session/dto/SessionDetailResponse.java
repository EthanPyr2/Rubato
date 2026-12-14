package com.ethan.rubato.session.dto;

import com.ethan.rubato.session.entity.SessionStatus;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

public record SessionDetailResponse(
        Long id,
        SessionStatus status,
        Instant startedAt,
        Instant endedAt,
        LocalDate practiceDate,
        Integer durationSeconds,
        Short focusRating,
        String notesMd,
        boolean reviewPending,
        List<SessionSectionResponse> sections
) {
}
