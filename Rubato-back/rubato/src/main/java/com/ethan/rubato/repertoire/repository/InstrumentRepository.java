package com.ethan.rubato.repertoire.repository;


import com.ethan.rubato.repertoire.entity.Instrument;
import org.springframework.data.jpa.repository.JpaRepository;


public interface InstrumentRepository extends JpaRepository<Instrument, Long> {

}
