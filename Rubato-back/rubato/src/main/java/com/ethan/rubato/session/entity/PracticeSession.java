package com.ethan.rubato.session.entity;

import com.ethan.rubato.repertoire.entity.AppUser;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "practice_session")
public class PracticeSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private AppUser user;


    @Column(nullable = false, length = 20)
    private String status = "IN_PROGRESS";

    @CreationTimestamp
    @Column(name = "started_at", nullable = false, updatable = false)
    private Instant startedAt;


    @Column(name = "ended_at")
    private Instant endedAt;


    @Column(name = "practice_date", nullable = false)
    private LocalDate practiceDate;


    @Column(name = "duration_seconds")
    private Integer durationSeconds;


    @Column(name = "focus_rating")
    private Short focusRating;

    @Column(name = "notes_md", columnDefinition = "text")
    private String notesMd;

    @Version
    @Column(nullable = false)
    private Integer version;
}
