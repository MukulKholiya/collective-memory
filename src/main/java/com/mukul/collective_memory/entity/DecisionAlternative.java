package com.mukul.collective_memory.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "decision_alternative")
public class DecisionAlternative{

    @Id
    @Column(columnDefinition = "uuid")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "decision_id", nullable = false)
    private Decision decision;

    @Column(nullable = false)
    private String title;

    private String description;
    private String pros;
    private String cons;

    @Column(name = "is_selected", nullable = false)
    private boolean selected;

    @Column(name = "created_at", nullable = false)
    private java.time.LocalDateTime createdAt;

    protected DecisionAlternative() {}

    public DecisionAlternative(
            UUID id,
            Decision decision,
            String title
    ) {
        this.id = id;
        this.decision = decision;
        this.title = title;
        this.selected = false;
    }

    public void select() {
        this.selected = true;
    }
}
