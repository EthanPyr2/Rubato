package com.ethan.rubato.repertoire.controller;

import com.ethan.rubato.repertoire.dto.PieceRequest;
import com.ethan.rubato.repertoire.dto.PieceSummaryResponse;
import com.ethan.rubato.repertoire.service.PieceService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/pieces")
public class PieceController {
    private final PieceService pieceService;

    @GetMapping
    public List<PieceSummaryResponse> findAll(@AuthenticationPrincipal UserDetails principal){
        return pieceService.findAll(principal.getUsername());
    }
    @GetMapping("/{id}")
    public PieceSummaryResponse findById(@AuthenticationPrincipal UserDetails principal, @PathVariable Long id){
        return pieceService.findById(principal.getUsername(), id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PieceSummaryResponse create(@AuthenticationPrincipal UserDetails principal, @Valid @RequestBody PieceRequest request){
        return pieceService.create(principal.getUsername(), request);
    }

}
