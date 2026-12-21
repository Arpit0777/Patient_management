package com.pm.doctorservice.dto;

import com.pm.doctorservice.model.Specialization;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record DoctorRequestDTO(

        @NotBlank(message = "First name is required")
        @Size(max = 100)
        String firstName,

        @NotBlank(message = "Last name is required")
        @Size(max = 100)
        String lastName,

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        @Size(max = 255)
        String email,

        @Pattern(
                regexp = "^$|^\\+?[0-9]{10,15}$",
                message = "Phone number must contain 10 to 15 digits"
        )
        String phone,

        @NotBlank(message = "License number is required")
        @Size(max = 50)
        String licenseNumber,

        @NotNull(message = "Specialization is required")
        Specialization specialization,

        @NotNull(message = "Consultation fee is required")
        @DecimalMin(value = "0.01", message = "Fee must be greater than zero")
        @Digits(integer = 10, fraction = 2)
        BigDecimal consultationFee

) {}