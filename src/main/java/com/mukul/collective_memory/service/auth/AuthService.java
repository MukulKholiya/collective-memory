package com.mukul.collective_memory.service.auth;


import com.mukul.collective_memory.dto.auth.LoginRequest;
import com.mukul.collective_memory.dto.auth.RegisterOrgRequest;

import java.util.UUID;

public interface AuthService {
    String authenticate(String email, String password, UUID organisationId);
    String registerOrganisation(RegisterOrgRequest request);
    String login(LoginRequest request);
}
