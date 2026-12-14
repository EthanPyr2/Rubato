package com.ethan.rubato.repertoire.dto;

import jakarta.validation.constraints.NotNull;

public record ArchiveRequest(
        @NotNull Boolean archived
) {
}
