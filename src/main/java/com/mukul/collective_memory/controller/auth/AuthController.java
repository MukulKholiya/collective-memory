package com.mukul.collective_memory.controller.auth;

import com.mukul.collective_memory.dto.auth.LoginRequest;
import com.mukul.collective_memory.dto.auth.LoginResponse;
import com.mukul.collective_memory.dto.auth.RegisterOrgRequest;
import com.mukul.collective_memory.service.auth.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {

        String token = authService.authenticate(
                request.email(),
                request.password(),
                request.organisationId()
        );

        return new LoginResponse(token, "Bearer", 3600);
    }

    @PostMapping("/register-org")
    public LoginResponse registerOrg(@Valid @RequestBody RegisterOrgRequest request) {

        String token = authService.registerOrganisation(request);

        return new LoginResponse(token, "Bearer", 3600);
    }
}
