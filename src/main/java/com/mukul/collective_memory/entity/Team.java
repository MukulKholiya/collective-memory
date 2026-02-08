package com.mukul.collective_memory.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "team",
        uniqueConstraints = @UniqueConstraint(columnNames = {"org_id","name"}))
public class Team extends BaseEntity{
    @Id
    @Column(columnDefinition = "uuid")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "org_id", nullable = false)
    private Organisation organisation;

    @Column(nullable = false)
    private String name;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    protected Team() {}

    public Team(UUID id, Organisation organisation, String name) {
        this.id = id;
        this.organisation = organisation;
        this.name = name;
    }

    public UUID getId() {
        return id;
    }

    public Organisation getOrganisation() {
        return organisation;
    }

    public String getName() {
        return name;
    }
}
