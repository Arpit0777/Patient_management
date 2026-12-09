package com.pm.patientservice.service;

import com.pm.patientservice.dto.PatientRequestDTO;
import com.pm.patientservice.dto.PatientResponseDTO;

import java.util.List;
import java.util.UUID;


public interface PatientService {
    public List<PatientResponseDTO> findAllPatient();
    public PatientResponseDTO savePatient(PatientRequestDTO patientDTO);
    PatientResponseDTO findPatientById(UUID id);
}
