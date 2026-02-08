package com.mukul.collective_memory.entity;

import com.mukul.collective_memory.enums.DecisionStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "decision")
public class Decision extends BaseEntity{
    @Id
    @Column(columnDefinition = "uuid")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id", nullable = false)
    private Team team;

    @Column(nullable = false)
    private String title;

    private String summary;

    private String context;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id")
    private User owner;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DecisionStatus status;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    protected Decision() {}

    public Decision(UUID id, Team team, String title, User owner) {
        this.id = id;
        this.team = team;
        this.title = title;
        this.owner = owner;
        this.status = DecisionStatus.DRAFT;
    }

    public void changeStatus(DecisionStatus newStatus) {
        this.status = newStatus;
    }
}
