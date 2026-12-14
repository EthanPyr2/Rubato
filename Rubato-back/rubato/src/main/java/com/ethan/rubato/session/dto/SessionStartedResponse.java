package com.ethan.rubato.session.dto;

import com.ethan.rubato.session.entity.SessionStatus;

import java.time.Instant;
import java.time.LocalDate;

public record SessionStartedResponse(
        Long id,
        SessionStatus status,
        Instant startedAt,
        LocalDate practiceDate
) {
}
