package com.ethan.rubato.session.entity;

import com.ethan.rubato.repertoire.entity.AppUser;
import com.ethan.rubato.repertoire.entity.Piece;
import com.ethan.rubato.repertoire.entity.Section;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

/**
 * Note perso ou conseil du prof, rattachée à une œuvre OU à une section
 * (CHECK piece_id IS NOT NULL OR section_id IS NOT NULL en base).
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "note")
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private AppUser user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "piece_id")
    private Piece piece;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "section_id")
    private Section section;


    @Column(nullable = false, length = 20)
    private String source = "PERSONAL";

    @Column(name = "content_md", nullable = false, columnDefinition = "text")
    private String contentMd;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;
}
