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


// TODO 2 — Déclarer la méthode de conversion vers PieceSummaryResponse
//   - Elle reçoit DEUX paramètres : la Piece, et le statut déjà calculé (String).
//     Le calcul RG-11 ne va PAS ici : un mapper copie des champs, il ne porte pas de règle
//     métier (c'est le rôle du service, cf. cahier des charges § 4.2).
//   - Elle renvoie un PieceSummaryResponse.
//   - Pas de corps : juste la signature, comme dans un repository Spring Data.

// TODO 3 — Repérer ce que MapStruct sait faire tout seul
//   Compare les composants du record PieceSummaryResponse avec les getters de Piece :
//   - Même nom des deux côtés (id, title, catalogueRef…) → mappé automatiquement.
//   - Nom différent ou champ imbriqué (composerId ← composer.id…) → il faut l'aider.
//   Question à te poser : lesquels des 11 champs du record sont dans le 2e cas ?

// TODO 4 — Aider MapStruct pour les champs du 2e cas
//   - Une annotation @Mapping par champ, au-dessus de la méthode.
//   - target = le nom du champ dans le record ; source = le chemin pour aller le chercher.
//   - Avec deux paramètres, le chemin source commence par le NOM DU PARAMÈTRE
//     (ex. « nomDuParametre.composer.id »).
//   - N'oublie pas le statut : sa source est directement ton 2e paramètre.

// TODO 5 — Vérifier
//   - Lance : ./mvnw compile
//     (ça échouera tant que PieceService n'est pas corrigé — tu peux commenter
//      temporairement le corps de toResponse pour tester le mapper seul)
//   - Ouvre target/generated-sources/annotations/com/ethan/rubato/repertoire/mapper/PieceMapperImpl.java
//     et lis le code généré : chaque champ du record doit être rempli.
//   - Si MapStruct affiche un warning « Unmapped target property », c'est qu'un champ
//     t'a échappé au TODO 3.

}
