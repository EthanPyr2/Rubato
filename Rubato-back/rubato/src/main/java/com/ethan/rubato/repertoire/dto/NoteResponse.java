package com.ethan.rubato.repertoire.dto;

import com.ethan.rubato.session.entity.NoteSource;

import java.time.Instant;

public record NoteResponse(
        Long id,
        Long pieceId,
        Long sectionId,
        NoteSource source,
        String contentMd,
        Instant createdAt
) {
}
