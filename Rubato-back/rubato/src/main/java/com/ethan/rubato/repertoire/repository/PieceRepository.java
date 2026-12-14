package com.ethan.rubato.repertoire.repository;

import com.ethan.rubato.repertoire.entity.Composer;
import com.ethan.rubato.repertoire.entity.Piece;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PieceRepository extends JpaRepository<Piece, Long> {
    List<Piece> findAllByUserEmailOrderByNameAsc(String email);
    Optional<Piece> findByIdAndUserEmail(Long id, String email);
    boolean existsByUserEmailAndNameIgnoreCase(String email, String name);
    boolean existsByUserEmailAndNameIgnoreCaseAndIdNot(String email, String name, Long id);
}
