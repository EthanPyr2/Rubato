package com.ethan.rubato.repertoire.controller;

import com.ethan.rubato.repertoire.dto.ComposerRequest;
import com.ethan.rubato.repertoire.dto.ComposerResponse;
import com.ethan.rubato.repertoire.service.ComposerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/composers")
public class ComposerController {
    private final ComposerService service;

    @GetMapping
    public List<ComposerResponse> findAll(@AuthenticationPrincipal UserDetails principal) {
        return service.findAll(principal.getUsername());
    }
    @GetMapping("/{id}")
    public ComposerResponse findById(@AuthenticationPrincipal UserDetails principal ,@PathVariable Long id){
        return service.findById(principal.getUsername(), id);
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ComposerResponse create(@AuthenticationPrincipal UserDetails principal, @Valid @RequestBody ComposerRequest request){
        return service.create(principal.getUsername(), request);
    }

    @PutMapping("/{id}")
    public ComposerResponse update(@AuthenticationPrincipal UserDetails principal, @PathVariable Long id, @Valid @RequestBody ComposerRequest request){
        return service.update(principal.getUsername(), id, request);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@AuthenticationPrincipal UserDetails principal, @PathVariable Long id){
        service.delete(principal.getUsername(), id);
    }

}
