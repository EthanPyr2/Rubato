package com.ethan.rubato.repertoire.controller;

import com.ethan.rubato.repertoire.dto.PieceSummaryResponse;
import com.ethan.rubato.repertoire.service.PieceService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/pieces")
public class PieceController {
    private final PieceService pieceService;

    @GetMapping
    public List<PieceSummaryResponse> findAll(@AuthenticationPrincipal UserDetails principal){
        return pieceService.getPiecesSummary(principal.getUsername());
    }
}
