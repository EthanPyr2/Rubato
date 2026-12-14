package com.ethan.rubato.repertoire.dto;

import com.ethan.rubato.repertoire.entity.SectionStatus;

public record SectionResponse(
        Long id,
        Long pieceId,
        String name,
        Integer position,
        Integer barStart,
        Integer barEnd,
        Short targetTempo,
        Short currentTempo,
        SectionStatus status,
        Integer progressPercent,
        boolean archived
) {
}
