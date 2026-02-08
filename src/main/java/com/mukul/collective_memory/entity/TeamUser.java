package com.mukul.collective_memory.entity;

import com.mukul.collective_memory.enums.TeamRole;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "team_user",
        uniqueConstraints = @UniqueConstraint(columnNames = {"team_id", "user_id"}),
        indexes = @Index(name = "idx_teamuser_user", columnList = "user_id")
)
public class TeamUser {

    @Id
    @Column(columnDefinition = "uuid")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id", nullable = false)
    private Team team;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(name = "team_role", nullable = false)
    private TeamRole teamRole;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    // Protected no-args constructor required by JPA
    protected TeamUser() {}

    // Constructor for controlled creation
    public TeamUser(UUID id, Team team, User user, TeamRole teamRole) {
        this.id = id;
        this.team = team;
        this.user = user;
        this.teamRole = teamRole;
        this.createdAt = LocalDateTime.now();
    }

    // Getters (no setters for immutability)
    public UUID getId() {
        return id;
    }

    public Team getTeam() {
        return team;
    }

    public User getUser() {
        return user;
    }

    public TeamRole getTeamRole() {
        return teamRole;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // Example domain method for changing role
    public void changeRole(TeamRole newRole) {
        this.teamRole = newRole;
    }
}
