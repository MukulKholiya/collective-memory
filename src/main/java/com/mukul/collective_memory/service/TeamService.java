package com.mukul.collective_memory.service;

import com.mukul.collective_memory.entity.Team;

import java.util.List;
import java.util.UUID;

public interface TeamService {

    Team createTeam(UUID organisationId, String name, UUID createdBy);

    Team updateTeam(UUID teamId, String name, UUID updatedBy);

    void deleteTeam(UUID teamId, UUID deletedBy);

    Team getTeam(UUID teamId);

    List<Team> listOrganisationTeams(UUID organisationId);
}
