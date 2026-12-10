package com.ethan.rubato.repertoire.repository;

import com.ethan.rubato.repertoire.entity.Piece;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PieceRepository extends JpaRepository<Piece, Long> {
}
