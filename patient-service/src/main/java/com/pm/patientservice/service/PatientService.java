package com.pm.patientservice.service;

import com.pm.patientservice.dto.PatientRequestDTO;
import com.pm.patientservice.dto.PatientResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;


public interface PatientService {
    Page<PatientResponseDTO> findAllPatients(Pageable pageable);
    public List<PatientResponseDTO> findAllPatient();
    public PatientResponseDTO savePatient(PatientRequestDTO patientDTO);
    PatientResponseDTO findPatientById(UUID id);
    PatientResponseDTO updatePatient(UUID id, PatientRequestDTO request);
    void deactivatePatient(UUID id);
}
