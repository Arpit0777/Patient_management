package com.pm.auth_service.dto;

import java.util.UUID;

public record RegisterResponse(
        UUID id,
        String firstName,
        String lastName,
        String email,
        String status,
        String message
) {}
