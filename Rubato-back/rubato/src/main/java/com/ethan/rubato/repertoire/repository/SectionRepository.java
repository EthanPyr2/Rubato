package com.ethan.rubato.repertoire.repository;

import com.ethan.rubato.repertoire.entity.Section;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public interface SectionRepository extends JpaRepository<Section, Long> {
    List<Section> findAllByPieceIdIn(Collection<Long> ids);

}
