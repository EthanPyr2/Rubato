package com.ethan.rubato.stats.dto;

public record PieceTimeResponse(
        Long pieceId,
        String title,
        int minutes
) {
}
