
package com.pm.patientservice.service;

import com.pm.patientservice.dto.PatientRequestDTO;
import com.pm.patientservice.dto.PatientResponseDTO;
import com.pm.patientservice.exception.EmailAlreadyExistsException;
import com.pm.patientservice.exception.PatientNotFoundException;
import com.pm.patientservice.mapper.PatientDTOMapper;
import com.pm.patientservice.model.Patient;
import com.pm.patientservice.repository.PatientServiceRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
public class PatientServiceImplementation implements PatientService {

    private final PatientServiceRepository patientServiceRepository;

    public PatientServiceImplementation(
            PatientServiceRepository patientServiceRepository) {
        this.patientServiceRepository = patientServiceRepository;
    }

    @Override
    public List<PatientResponseDTO> findAllPatient() {

        return patientServiceRepository.findAll()
                .stream()
                .map(PatientDTOMapper::toResponseDTO)
                .toList();
    }

    @Override
    public PatientResponseDTO savePatient(PatientRequestDTO patientDTO) {

        String normalizedEmail = patientDTO.getEmail()
                .trim()
                .toLowerCase(Locale.ROOT);

        if (patientServiceRepository.existsByEmailIgnoreCase(normalizedEmail)) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        patientDTO.setEmail(normalizedEmail);

        Patient patient = PatientDTOMapper.toEntity(patientDTO);

        Patient savedPatient = patientServiceRepository.save(patient);

        return PatientDTOMapper.toResponseDTO(savedPatient);
    }

    @Override
    public PatientResponseDTO findPatientById(UUID id) {

        Patient patient = patientServiceRepository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException(
                        "Patient not found with ID: " + id
                ));

        return PatientDTOMapper.toResponseDTO(patient);
    }
}
