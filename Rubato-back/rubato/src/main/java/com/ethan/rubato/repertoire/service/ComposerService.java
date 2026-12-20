package com.ethan.rubato.repertoire.service;

import com.ethan.rubato.auth.repository.AppUserRepository;
import com.ethan.rubato.repertoire.dto.ComposerRequest;
import com.ethan.rubato.repertoire.dto.ComposerResponse;
import com.ethan.rubato.repertoire.entity.AppUser;
import com.ethan.rubato.repertoire.entity.Composer;
import com.ethan.rubato.repertoire.mapper.ComposerMapper;
import com.ethan.rubato.repertoire.repository.ComposerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ComposerService {
    private final ComposerRepository composerRepository;
    private final AppUserRepository userRepository;
    private final ComposerMapper composerMapper;

    @Transactional(readOnly = true)
    public List<ComposerResponse> findAll(String email) {
        return composerRepository.findAllByUserEmailOrderByNameAsc(email)
                .stream()
                .map(composerMapper::composerToResponse)
                .toList();
    }
    @Transactional
    public ComposerResponse create(String email, ComposerRequest request) {
        AppUser user = userRepository.findByEmail(email).orElseThrow();
        String name = request.name().trim();
        if(composerRepository.existsByUserEmailAndNameIgnoreCase(email, name)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Le compositeur existe déjà");
        }


        Composer composer = new Composer();
        composer.setUser(user);
        composer.setName(name);
        composer.setPeriod(request.period());

        return composerMapper.composerToResponse(composerRepository.save(composer));
    }
    @Transactional(readOnly = true)
    public ComposerResponse findById(String email, Long id) {
       Composer ownedComposer = getOwnedComposer(email, id);
       return composerMapper.composerToResponse(ownedComposer);
    }
    @Transactional
    public ComposerResponse update(String email, Long id, ComposerRequest request) {
        Composer ownedComposer = getOwnedComposer(email, id);
        String name = request.name().trim();
        if(composerRepository.existsByUserEmailAndNameIgnoreCaseAndIdNot(email, name, id)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Le compositeur existe déjà");
        }
        ownedComposer.setName(name);
        ownedComposer.setPeriod(request.period());
        Composer updatedComposer = composerRepository.save(ownedComposer);
        return composerMapper.composerToResponse(updatedComposer);
    }
    @Transactional
    public void delete(String email, Long id) {
        Composer ownedComposer = getOwnedComposer(email, id);
        composerRepository.delete(ownedComposer);
    }

    private Composer getOwnedComposer(String email, Long id) {
        return composerRepository.findByIdAndUserEmail(id,email).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Compositeur introuvable"));
    }

}
