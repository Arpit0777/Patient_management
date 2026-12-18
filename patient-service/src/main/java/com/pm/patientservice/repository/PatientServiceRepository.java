package com.pm.patientservice.repository;

import com.pm.patientservice.dto.PatientRequestDTO;
import com.pm.patientservice.dto.PatientResponseDTO;
import com.pm.patientservice.model.Patient;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PatientServiceRepository extends JpaRepository<Patient, UUID>{
       boolean existsByEmailIgnoreCase(String email);
       Page<Patient> findByStatus(String status, Pageable pageable);

}
