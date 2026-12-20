package com.ethan.rubato.repertoire.mapper;

import com.ethan.rubato.repertoire.dto.PieceSummaryResponse;
import com.ethan.rubato.repertoire.entity.Piece;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface PieceMapper {


    @Mapping(target = "composerId", source = "piece.composer.id")
    @Mapping(target = "composerName", source = "piece.composer.name")
    @Mapping(target = "instrumentId", source = "piece.instrument.id")
    @Mapping(target = "instrumentName", source = "piece.instrument.name")
    @Mapping(target = "status", source = "status")
    PieceSummaryResponse pieceToSummary(Piece piece, String status);




}
