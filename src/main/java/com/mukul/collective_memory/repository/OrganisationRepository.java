package com.mukul.collective_memory.repository;

import com.mukul.collective_memory.entity.Organisation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
@Repository
public interface OrganisationRepository extends BaseRepository<Organisation> {
    /**
     * Find an organisation by name (only active, not deleted)
     */
    Optional<Organisation> findByNameAndDeletedAtIsNull(String name);

    /**
     * Check if organisation exists by name (active only)
     */
    boolean existsByNameAndDeletedAtIsNull(String name);
}
