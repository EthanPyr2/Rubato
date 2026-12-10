package com.ethan.rubato.repertoire.repository;

import com.ethan.rubato.repertoire.entity.Composer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ComposerRepository extends JpaRepository<Composer, Long> {
    List<Composer> findAllByUserEmailOrderByNameAsc(String email);
    Optional<Composer> findByIdAndUserEmail(Long id, String email);
    boolean existsByUserEmailAndNameIgnoreCase(String email, String name);
    boolean existsByUserEmailAndNameIgnoreCaseAndIdNot(String email, String name, Long id);
}