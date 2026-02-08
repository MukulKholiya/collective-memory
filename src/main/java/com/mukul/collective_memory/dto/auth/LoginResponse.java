package com.mukul.collective_memory.dto.auth;

public record LoginResponse(
        String accessToken,
        String tokenType,
        long expiresIn
) {}
