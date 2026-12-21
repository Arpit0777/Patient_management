package com.pm.doctorservice.mapper;

import com.pm.doctorservice.dto.DoctorRequestDTO;
import com.pm.doctorservice.dto.DoctorResponseDTO;
import com.pm.doctorservice.model.Doctor;

import java.util.Locale;

public final class DoctorMapper {

    private DoctorMapper() {
        // Utility class
    }

    public static Doctor toEntity(DoctorRequestDTO request) {
        return new Doctor(
                request.firstName().trim(),
                request.lastName().trim(),
                request.email().trim().toLowerCase(),
                normalizePhone(request.phone()),
                request.licenseNumber().trim().toUpperCase(),
                request.specialization(),
                request.consultationFee()
        );
    }

    public static DoctorResponseDTO toResponseDTO(Doctor doctor) {
        return new DoctorResponseDTO(
                doctor.getId(),
                doctor.getFirstName(),
                doctor.getLastName(),
                doctor.getEmail(),
                doctor.getPhone(),
                doctor.getLicenseNumber(),
                doctor.getSpecialization(),
                doctor.getConsultationFee(),
                doctor.isActive(),
                doctor.getVersion(),
                doctor.getCreatedAt(),
                doctor.getUpdatedAt()
        );
    }

    private static String normalizePhone(String phone) {
        if (phone == null || phone.isBlank()) {
            return null;
        }
        return phone.trim();
    }
}
