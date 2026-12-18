package com.ethan.rubato.repertoire.service;

import com.ethan.rubato.repertoire.dto.PieceSummaryResponse;
import com.ethan.rubato.repertoire.entity.Piece;
import com.ethan.rubato.repertoire.mapper.PieceMapper;
import com.ethan.rubato.repertoire.repository.PieceRepository;
import com.ethan.rubato.repertoire.entity.Section;
import com.ethan.rubato.repertoire.repository.SectionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PieceService {
    private final PieceRepository pieceRepository;
    private final SectionRepository sectionRepository;
    private final PieceMapper pieceMapper;

    private String statusDef(List<Section> sections ) {
        if (sections.stream().allMatch(s -> s.getStatus().equals("TO_SIGHT_READ"))) {
            return "TO_SIGHT_READ";
        } else if (sections.stream().allMatch(s -> s.getStatus().equals("MASTERED"))) {
            return "MASTERED";
        }
        else {
            return "IN_PROGRESS";
        }
    }
    @Transactional(readOnly = true)
    public List<PieceSummaryResponse> getPiecesSummary(String email) {
        List<Piece> userPiece = pieceRepository.findAllByUserEmailOrderByTitleAsc(email);
        List<Long> piecesIds = userPiece.stream().map(Piece::getId).toList();
        List<Section> sections = sectionRepository.findAllByPieceIdIn(piecesIds);
        Map<Long, List<Section>> sectionsMap = sections.stream().collect(Collectors.groupingBy(s -> s.getPiece().getId()));
        List<PieceSummaryResponse> responses = userPiece.stream()
                .map(p ->{
                    List<Section> pieceSection = sectionsMap.getOrDefault(p.getId(), List.of());
                    String sectionStatus = statusDef(pieceSection);
                    return pieceMapper.pieceToSummary(p, sectionStatus);}
                    ).toList();
        return responses;

    }



}
