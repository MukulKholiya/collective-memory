package com.mukul.collective_memory.security.jwt;

import java.util.UUID;

public class JwtPrincipal {

    private final UUID userId;
    private final UUID orgId;
    private final String role;

    public JwtPrincipal(UUID userId, UUID orgId, String role) {
        this.userId = userId;
        this.orgId = orgId;
        this.role = role;
    }

    public UUID getUserId() {
        return userId;
    }

    public UUID getOrgId() {
        return orgId;
    }

    public String getRole() {
        return role;
    }
}
