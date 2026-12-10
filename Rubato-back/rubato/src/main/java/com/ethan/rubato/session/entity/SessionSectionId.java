package com.ethan.rubato.session.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;


@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode
@Embeddable
public class SessionSectionId implements Serializable {

    @Column(name = "session_id")
    private Long sessionId;

    @Column(name = "section_id")
    private Long sectionId;

    public SessionSectionId(Long sessionId, Long sectionId) {
        this.sessionId = sessionId;
        this.sectionId = sectionId;
    }
}
