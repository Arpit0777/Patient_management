package com.pm.doctorservice.repository;

import com.pm.doctorservice.model.Doctor;
import com.pm.doctorservice.model.Specialization;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface DoctorRepository
        extends JpaRepository<Doctor, UUID> {

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByLicenseNumberIgnoreCase(String licenseNumber);

    boolean existsByEmailIgnoreCaseAndIdNot(
            String email,
            UUID id
    );

    boolean existsByLicenseNumberIgnoreCaseAndIdNot(
            String licenseNumber,
            UUID id
    );

    Optional<Doctor> findByIdAndActiveTrue(UUID id);

    Page<Doctor> findAllByActiveTrue(Pageable pageable);

    Page<Doctor> findAllByActiveTrueAndSpecialization(
            Specialization specialization,
            Pageable pageable
    );
}