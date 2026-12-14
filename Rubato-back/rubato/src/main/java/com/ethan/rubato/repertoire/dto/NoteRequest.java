package com.ethan.rubato.repertoire.dto;

import com.ethan.rubato.session.entity.NoteSource;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record NoteRequest(
        Long sectionId,
        @NotNull NoteSource source,
        @NotBlank String contentMd
) {
}
