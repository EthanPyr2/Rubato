package com.ethan.rubato.repertoire.dto;

import com.ethan.rubato.repertoire.entity.SectionStatus;

import java.time.LocalDate;

public record PieceSummaryResponse(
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
        SectionStatus status
) {
}
