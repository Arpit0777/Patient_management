package com.pm.patientservice.mapper;

import com.pm.patientservice.dto.PatientRequestDTO;
import com.pm.patientservice.dto.PatientResponseDTO;
import com.pm.patientservice.model.Patient;

import java.time.LocalDate;

public class PatientDTOMapper {
    public static PatientResponseDTO toResponseDTO(Patient patient){
        PatientResponseDTO patientResponseDTO = new PatientResponseDTO();
        patientResponseDTO.setDateOfBirth(patient.getDateOfBirth());
        patientResponseDTO.setEmail(patient.getEmail());
        patientResponseDTO.setId(patient.getId());
        patientResponseDTO.setFirstName(patient.getFirstName());
        patientResponseDTO.setLastName(patient.getLastName());

        return patientResponseDTO;
    }

    public static Patient toEntity(PatientRequestDTO patientRequestDTO){
        Patient patient = new Patient();
        patient.setDateOfBirth(patientRequestDTO.getDateOfBirth());
        patient.setEmail(patientRequestDTO.getEmail());;
        patient.setFirstName(patientRequestDTO.getFirstName());
        patient.setLastName(patientRequestDTO.getLastName());

        return patient;
    }
}
