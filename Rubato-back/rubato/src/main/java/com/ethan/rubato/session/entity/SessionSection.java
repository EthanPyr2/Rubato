package com.ethan.rubato.session.entity;

import com.ethan.rubato.repertoire.entity.Section;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Jointure portante entre une session et une section travaillée :
 * temps passé, tempo atteint et statut fixé dans le bilan.
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "session_section")
public class SessionSection {

    @EmbeddedId
    private SessionSectionId id = new SessionSectionId();

    @MapsId("sessionId")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "session_id", nullable = false)
    private PracticeSession session;

    @MapsId("sectionId")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "section_id", nullable = false)
    private Section section;


    @Column(name = "seconds_spent", nullable = false)
    private Integer secondsSpent = 0;


    @Column(name = "tempo_reached")
    private Short tempoReached;


    @Column(name = "status_after", length = 20)
    private String statusAfter;
}
