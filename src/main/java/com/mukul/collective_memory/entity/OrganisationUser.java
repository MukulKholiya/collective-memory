package com.mukul.collective_memory.entity;

import com.mukul.collective_memory.enums.OrgRole;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "organisation_user",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "organisation_user_org_id_user_id_key",
                        columnNames = {"org_id", "user_id"}
                )
        },
        indexes = {
                @Index(
                        name = "idx_orguser_user",
                        columnList = "user_id"
                )
        }
)
public class OrganisationUser{
    @Id
    @Column(name = "id", nullable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "org_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "organisation_user_org_id_fkey")
    )
    private Organisation organisation;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "user_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "organisation_user_user_id_fkey")
    )
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(name = "org_role", nullable = false)
    private OrgRole orgRole;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    protected OrganisationUser() {}

    public OrganisationUser(
            UUID id,
            Organisation organisation,
            User user,
            OrgRole orgRole
    ) {
        this.id = id;
        this.organisation = organisation;
        this.user = user;
        this.orgRole = orgRole;
        this.createdAt = LocalDateTime.now();
    }


    public OrgRole getOrgRole(){
        return orgRole;
    }
}
