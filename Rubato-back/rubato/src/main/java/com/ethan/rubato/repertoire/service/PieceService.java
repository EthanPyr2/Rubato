package com.ethan.rubato.repertoire.service;

import com.ethan.rubato.auth.repository.AppUserRepository;
import com.ethan.rubato.repertoire.dto.PieceRequest;
import com.ethan.rubato.repertoire.dto.PieceSummaryResponse;
import com.ethan.rubato.repertoire.entity.*;
import com.ethan.rubato.repertoire.mapper.PieceMapper;
import com.ethan.rubato.repertoire.repository.ComposerRepository;
import com.ethan.rubato.repertoire.repository.InstrumentRepository;
import com.ethan.rubato.repertoire.repository.PieceRepository;
import com.ethan.rubato.repertoire.repository.SectionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;


import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PieceService {
    private final PieceRepository pieceRepository;
    private final SectionRepository sectionRepository;
    private final PieceMapper pieceMapper;
    private final AppUserRepository userRepository;
    private final ComposerRepository composerRepository;
    private final InstrumentRepository instrumentRepository;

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
    public List<PieceSummaryResponse> findAll(String email) {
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
    @Transactional(readOnly = true)
    public PieceSummaryResponse findById(String email, Long id){
        Piece userPiece = pieceRepository.findByIdAndUserEmail(id, email)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"Pièce introuvable"));
        List<Section> sections = sectionRepository.findAllByPieceIdIn(List.of(id));
        String status = statusDef(sections);
        return pieceMapper.pieceToSummary(userPiece, status);
    }
    @Transactional
    public PieceSummaryResponse create(String email, PieceRequest request) {
        AppUser user = userRepository.findByEmail(email).orElseThrow();
        Composer composer = composerRepository.findByIdAndUserEmail(request.composerId(), email)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Compositeur introuvable"));
        Instrument instrument = instrumentRepository.findById(request.instrumentId())
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"Instrument introuvable"));
        String title = request.title().trim();
        String catalogueRef = request.catalogueRef() != null && !request.catalogueRef().isBlank() ? request.catalogueRef().trim() : null;

        Piece piece = new Piece();
        piece.setUser(user);
        piece.setTitle(title);
        piece.setCatalogueRef(catalogueRef);
        piece.setComposer(composer);
        piece.setInstrument(instrument);
        piece.setDifficulty(request.difficulty());
        piece.setGoalDate(request.goalDate());
        Piece pieceSaved = pieceRepository.save(piece);

        Section section = new Section();
        section.setPiece(pieceSaved);
        section.setName("Œuvre complète");
        section.setPosition(1);
        Section savedSection = sectionRepository.save(section);

        String status = statusDef(List.of(savedSection));
        return pieceMapper.pieceToSummary(pieceSaved, status);
    }



}
