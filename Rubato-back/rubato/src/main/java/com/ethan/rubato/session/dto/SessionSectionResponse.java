package com.ethan.rubato.session.dto;

import com.ethan.rubato.repertoire.entity.SectionStatus;

public record SessionSectionResponse(
        Long sectionId,
        String sectionName,
        Long pieceId,
        String pieceTitle,
        Integer secondsSpent,
        Short tempoReached,
        SectionStatus statusAfter
) {
}
