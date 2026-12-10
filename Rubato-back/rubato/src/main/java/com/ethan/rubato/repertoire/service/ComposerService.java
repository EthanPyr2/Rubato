package com.ethan.rubato.repertoire.service;

import com.ethan.rubato.auth.repository.AppUserRepository;
import com.ethan.rubato.repertoire.dto.ComposerRequest;
import com.ethan.rubato.repertoire.dto.ComposerResponse;
import com.ethan.rubato.repertoire.entity.AppUser;
import com.ethan.rubato.repertoire.entity.Composer;
import com.ethan.rubato.repertoire.repository.ComposerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ComposerService {
    private final ComposerRepository composerRepository;
    private final AppUserRepository userRepository;

    public List<ComposerResponse> findAll(String email) {
        return composerRepository.findAllByUserEmailOrderByNameAsc(email)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public ComposerResponse create(String email, ComposerRequest request) {
        // BONUS : si existsByUserEmailAndName(...) → 409 CONFLICT (comme dans register)
        AppUser user = userRepository.findByEmail(email).orElseThrow();
        String name = request.name().trim();
        if(composerRepository.existsByUserEmailAndNameIgnoreCase(email, name)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Le compositeur existe déjà");
        }


        Composer composer = new Composer();
        composer.setUser(user);
        composer.setName(name);
        composer.setPeriod(request.period());

        return toResponse(composerRepository.save(composer));
    }

    public ComposerResponse findById(String email, Long id) {
       Composer ownedComposer = getOwnedComposer(email, id);
       return toResponse(ownedComposer);
    }

    public ComposerResponse update(String email, Long id, ComposerRequest request) {
        Composer ownedComposer = getOwnedComposer(email, id);
        String name = request.name().trim();
        if(composerRepository.existsByUserEmailAndNameIgnoreCaseAndIdNot(email, name, id)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Le compositeur existe déjà");
        }
        ownedComposer.setName(name);
        ownedComposer.setPeriod(request.period());
        Composer updatedComposer = composerRepository.save(ownedComposer);
        return toResponse(updatedComposer);
    }

    public void delete(String email, Long id) {
        Composer ownedComposer = getOwnedComposer(email, id);
        composerRepository.delete(ownedComposer);
    }

    private Composer getOwnedComposer(String email, Long id) {
        return composerRepository.findByIdAndUserEmail(id,email).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Compositeur introuvable"));
    }

    private ComposerResponse toResponse(Composer composer) {
        return new ComposerResponse(composer.getId(), composer.getName(), composer.getPeriod());
    }
}
