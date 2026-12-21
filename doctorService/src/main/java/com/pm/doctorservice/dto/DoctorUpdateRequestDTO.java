package com.pm.doctorservice.dto;

import com.pm.doctorservice.model.Specialization;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record DoctorUpdateRequestDTO(

        @NotBlank
        @Size(max = 100)
        String firstName,

        @NotBlank
        @Size(max = 100)
        String lastName,

        @Pattern(
                regexp = "^$|^\\+?[0-9]{10,15}$",
                message = "Invalid phone number"
        )
        String phone,

        @NotNull
        Specialization specialization,

        @NotNull
        @DecimalMin("0.01")
        @Digits(integer = 10, fraction = 2)
        BigDecimal consultationFee

) {}