package com.mukul.collective_memory.service;

import com.mukul.collective_memory.entity.Decision;
import com.mukul.collective_memory.enums.DecisionStatus;

import java.util.List;
import java.util.UUID;

public interface DecisionService {

    /**
     * Create a new decision inside a team
     */
    Decision createDecision(
            UUID teamId,
            String title,
            String summary,
            String context,
            UUID createdBy
    );

    /**
     * Update decision content
     */
    Decision updateDecision(
            UUID decisionId,
            String title,
            String summary,
            String context,
            UUID updatedBy
    );

    /**
     * Soft delete decision (owner only)
     */
    void deleteDecision(UUID decisionId, UUID deletedBy);

    /**
     * Get a single active decision
     */
    Decision getDecision(UUID decisionId);

    /**
     * List all active decisions of a team
     */
    List<Decision> listTeamDecisions(UUID teamId);

    /**
     * Change decision status and record history
     */
    Decision changeStatus(
            UUID decisionId,
            DecisionStatus newStatus,
            String reason,
            UUID changedBy
    );
}
