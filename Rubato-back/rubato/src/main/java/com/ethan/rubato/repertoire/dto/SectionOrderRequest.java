package com.ethan.rubato.repertoire.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record SectionOrderRequest(
        @NotEmpty List<@NotNull Long> sectionIds
) {
}
