package com.mukul.collective_memory.entity;

import com.mukul.collective_memory.enums.DecisionStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "decision_status_history")
public class DecisionStatusHistory{
    @Id
    @Column(columnDefinition = "uuid")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "decision_id", nullable = false)
    private Decision decision;

    @Enumerated(EnumType.STRING)
    @Column(name = "old_status")
    private DecisionStatus oldStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "new_status", nullable = false)
    private DecisionStatus newStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "changed_by")
    private User changedBy;

    private String reason;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    protected DecisionStatusHistory() {}

    public DecisionStatusHistory(
            UUID id,
            Decision decision,
            DecisionStatus oldStatus,
            DecisionStatus newStatus,
            User changedBy,
            String reason
    ) {
        this.id = id;
        this.decision = decision;
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
        this.changedBy = changedBy;
        this.reason = reason;
    }
}
