package com.mukul.collective_memory.repository;

import com.mukul.collective_memory.entity.Decision;
import com.mukul.collective_memory.enums.DecisionStatus;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface DecisionRepository extends BaseRepository<Decision> {

    /**
     * Get all decisions of a team (active only)
     */
    List<Decision> findByTeamIdAndDeletedAtIsNull(UUID teamId);

    /**
     * Get decisions of a team filtered by status
     */
    List<Decision> findByTeamIdAndStatusAndDeletedAtIsNull(UUID teamId, DecisionStatus status);
}
