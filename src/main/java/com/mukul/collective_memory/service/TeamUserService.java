package com.mukul.collective_memory.service;

import com.mukul.collective_memory.entity.TeamUser;

import java.util.List;
import java.util.UUID;

public interface TeamUserService {

    TeamUser addUserToTeam(
            UUID teamId,
            UUID userId,
            UUID addedBy
    );

    void removeUserFromTeam(
            UUID teamId,
            UUID userId,
            UUID removedBy
    );

    List<TeamUser> listTeamUsers(UUID teamId);
}
