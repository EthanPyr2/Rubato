package com.ethan.rubato.repertoire.dto;

import com.ethan.rubato.repertoire.entity.SectionStatus;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

public record PieceDetailResponse(
        Long id,
        String title,
        String catalogueRef,
        Long composerId,
        String composerName,
        Long instrumentId,
        String instrumentName,
        Short difficulty,
        LocalDate goalDate,
        boolean archived,
        SectionStatus status,
        Instant createdAt,
        Instant updatedAt,
        List<SectionResponse> sections
) {
}
