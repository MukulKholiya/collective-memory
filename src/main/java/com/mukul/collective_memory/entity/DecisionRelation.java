package com.mukul.collective_memory.entity;

import com.mukul.collective_memory.enums.DecisionRelationType;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "decision_relation",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"from_decision_id", "to_decision_id", "relation_type"}
        )
)
public class DecisionRelation{
    @Id
    @Column(columnDefinition = "uuid")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "from_decision_id", nullable = false)
    private Decision fromDecision;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "to_decision_id", nullable = false)
    private Decision toDecision;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DecisionRelationType relationType;

    @Column(name = "created_at", nullable = false)
    private java.time.LocalDateTime createdAt;

    protected DecisionRelation() {}

    public DecisionRelation(
            UUID id,
            Decision from,
            Decision to,
            DecisionRelationType type
    ) {
        this.id = id;
        this.fromDecision = from;
        this.toDecision = to;
        this.relationType = type;
    }
}
