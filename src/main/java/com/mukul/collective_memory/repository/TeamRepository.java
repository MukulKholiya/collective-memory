package com.mukul.collective_memory.repository;

import com.mukul.collective_memory.entity.Team;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TeamRepository extends BaseRepository<Team> {

    /**
     * Get all teams of an organisation (active only)
     */
    List<Team> findByOrganisationIdAndDeletedAtIsNull(UUID orgId);

    /**
     * Find a team by org + name
     */
    Optional<Team> findByOrganisationIdAndNameAndDeletedAtIsNull(UUID orgId, String name);

    /**
     * Check if team exists in org with name
     */
    boolean existsByOrganisationIdAndNameAndDeletedAtIsNull(UUID orgId, String name);
}
