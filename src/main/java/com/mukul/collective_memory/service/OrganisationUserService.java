package com.mukul.collective_memory.service;

import com.mukul.collective_memory.entity.OrganisationUser;

import java.util.List;
import java.util.UUID;

public interface OrganisationUserService {

    OrganisationUser addUserToOrganisation(
            UUID organisationId,
            UUID userId,
            UUID addedBy
    );

    void removeUserFromOrganisation(
            UUID organisationId,
            UUID userId,
            UUID removedBy
    );

    List<OrganisationUser> listOrganisationUsers(UUID organisationId);
}
