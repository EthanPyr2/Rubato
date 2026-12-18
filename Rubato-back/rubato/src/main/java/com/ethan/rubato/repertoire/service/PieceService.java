package com.ethan.rubato.repertoire.service;

import com.ethan.rubato.auth.repository.AppUserRepository;
import com.ethan.rubato.repertoire.dto.PieceSummaryResponse;
import com.ethan.rubato.repertoire.entity.Piece;
import com.ethan.rubato.repertoire.repository.PieceRepository;
import com.ethan.rubato.repertoire.entity.Section;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PieceService {
    private final PieceRepository pieceRepository;
    private final AppUserRepository userRepository;

    /*public List<PieceSummaryResponse> findAll(String email){
        return pieceRepository.findAllByUserEmailOrderByNameAsc(email)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private  PieceSummaryResponse toResponse(Piece piece, Section section){
        return new PieceSummaryResponse(
                piece.getId(),
                piece.getTitle(),
                piece.getCatalogueRef(),
                piece.getComposer().getId(),
                piece.getComposer().getName(),
                piece.getInstrument().getId(),
                piece.getInstrument().getName(),
                piece.getDifficulty(),
                piece.getGoalDate(),
                piece.getArchived(),
                piece.get
                );
    }

     */

    // ÉTAPE 3b — findAll avec le mapper et le statut RG-11 (après SectionRepository)

    // TODO 1 — Les dépendances
    //   - Ajoute deux champs « private final » : ton PieceMapper et ton SectionRepository.
    //     @RequiredArgsConstructor les injecte tout seul, rien d'autre à écrire.
    //   - userRepository ne sert pas dans findAll : garde-le seulement si tu en as besoin
    //     ailleurs (création d'œuvre…), sinon supprime-le.

    // TODO 2 — La méthode qui calcule le statut (RG-11)
    //   - Méthode private, reçoit une List<Section>, renvoie un String.
    //   - RG-11 : « MASTERED si toutes ses sections le sont, TO_SIGHT_READ si toutes
    //     le sont, sinon IN_PROGRESS ».
    //   - Outil utile : stream().allMatch(s -> ...) renvoie true si TOUS les éléments
    //     vérifient la condition.
    //   - Attention, status est un String dans Section : compare avec .equals(),
    //     jamais avec == (== compare les références, pas le texte).
    //   - Cas limite : liste vide. RG-14 dit qu'il y a toujours au moins une section,
    //     mais que renvoyer si ça arrive quand même ? (null est un choix raisonnable)
    //   - Piège : allMatch sur une liste vide renvoie true ! Traite le cas vide EN PREMIER.

    // TODO 3 — Réécrire findAll(String email)
    //   a) Charger les œuvres de l'utilisateur (ta méthode OrderByTitleAsc renommée).
    //   b) Extraire leurs ids dans une List<Long> (stream + map(Piece::getId) + toList()).
    //   c) Charger toutes les sections de ces œuvres en UNE requête (ta méthode du TODO 2
    //      de SectionRepository).
    //   d) Les regrouper par œuvre dans une Map<Long, List<Section>> :
    //      Collectors.groupingBy(s -> s.getPiece().getId())
    //   e) Pour chaque œuvre : récupérer ses sections dans la Map
    //      (getOrDefault(id, List.of()) pour éviter un null), calculer le statut
    //      (TODO 2), puis appeler ton mapper avec l'œuvre et le statut.
    //   f) Renvoyer la liste.
    //   - Annote la méthode @Transactional(readOnly = true) (cahier § 4.2 : lecture).
    //     Import : org.springframework.transaction.annotation.Transactional

    // TODO 4 — Nettoyer
    //   Supprime l'ancien bloc commenté (findAll + toResponse) et les imports inutiles.

    // TODO 5 — Vérifier
    //   ./mvnw test doit rester vert. Pour voir le vrai résultat, il faudra un
    //   contrôleur (GET /api/pieces) et des données : ce sera l'étape suivante.
}
