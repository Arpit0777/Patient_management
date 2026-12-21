package com.pm.doctorservice.dto;

import com.pm.doctorservice.model.Specialization;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public record DoctorResponseDTO(
        UUID id,
        String firstName,
        String lastName,
        String email,
        String phone,
        String licenseNumber,
        Specialization specialization,
        BigDecimal consultationFee,
        boolean active,
        Long version,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt
) {}