package com.mukul.collective_memory.repository;

import com.mukul.collective_memory.entity.OrganisationUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface OrganisationUserRepository extends JpaRepository<OrganisationUser,UUID> {

    Optional<OrganisationUser> findByOrganisationIdAndUserId(UUID orgId, UUID userId);
}
