package com.mukul.collective_memory.entity;

import com.mukul.collective_memory.enums.OrgPlan;
import com.mukul.collective_memory.enums.OrgStatus;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.UUID;
@Entity
@Table(name = "Organisation")
public class Organisation extends BaseEntity {

    @Id
    @Column(columnDefinition = "uuid")
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)

    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "plan", columnDefinition = "org_plan", nullable = false)
    private OrgPlan plan;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "status", columnDefinition = "org_status", nullable = false)
    private OrgStatus status;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    protected Organisation() {}

    public Organisation(UUID id, String name, OrgPlan plan) {
        this.id = id;
        this.name = name;
        this.plan = plan;
        this.status = OrgStatus.ACTIVE;
    }
    public UUID getId(){ return id; }
}
