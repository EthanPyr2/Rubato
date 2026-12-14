package com.ethan.rubato.stats.dto;

import java.util.List;

public record SectionTempoResponse(
        Long sectionId,
        String sectionName,
        Short targetTempo,
        List<TempoPointResponse> points
) {
}
