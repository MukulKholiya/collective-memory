package com.mukul.collective_memory.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegisterOrgRequest(

        @NotBlank
        String organisationName,

        @NotBlank
        String ownerName,

        @Email
        @NotBlank
        String email,

        @NotBlank
        String password

) {}
