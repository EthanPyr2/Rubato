package com.ethan.rubato.stats.dto;

import java.time.LocalDate;

public record NeglectedSectionResponse(
        Long sectionId,
        String sectionName,
        Long pieceId,
        String pieceTitle,
        LocalDate lastPracticedOn
) {
}
