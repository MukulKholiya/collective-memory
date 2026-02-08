package com.mukul.collective_memory.service;

import com.mukul.collective_memory.entity.Organisation;

import java.util.List;
import java.util.UUID;

public interface OrganisationService {

    Organisation createOrganisation(String name, UUID ownerId);

    Organisation updateOrganisation(UUID organisationId, String name, UUID updatedBy);

    void deleteOrganisation(UUID organisationId, UUID deletedBy);

    Organisation getOrganisation(UUID organisationId);

    List<Organisation> listOrganisations(UUID userId);
}
