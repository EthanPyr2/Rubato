package com.ethan.rubato.session.entity;

import com.ethan.rubato.repertoire.entity.Piece;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "section",
        uniqueConstraints = @UniqueConstraint(name = "uq_section_piece_position", columnNames = {"piece_id", "position"}))
public class Section {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "piece_id", nullable = false)
    private Piece piece;

    @Column(nullable = false, length = 100)
    private String name;


    @Column(nullable = false)
    private Integer position;


    @Column(name = "bar_start")
    private Integer barStart;

    @Column(name = "bar_end")
    private Integer barEnd;


    @Column(name = "target_tempo")
    private Short targetTempo;

    @Column(name = "current_tempo")
    private Short currentTempo;


    @Column(nullable = false, length = 20)
    private String status = "TO_SIGHT_READ";

    @Column(nullable = false)
    private Boolean archived = false;
}
