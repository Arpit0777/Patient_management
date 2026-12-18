
package com.pm.patientservice.service;

import com.pm.patientservice.dto.PatientRequestDTO;
import com.pm.patientservice.dto.PatientResponseDTO;
import com.pm.patientservice.exception.EmailAlreadyExistsException;
import com.pm.patientservice.exception.PatientNotFoundException;
import com.pm.patientservice.mapper.PatientDTOMapper;
import com.pm.patientservice.model.Patient;
import com.pm.patientservice.repository.PatientServiceRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
    @Transactional(readOnly = true)
    public Page<PatientResponseDTO> findAllPatients(
            Pageable pageable) {

        return patientServiceRepository.findByStatus("ACTIVE", pageable)
                .map(PatientDTOMapper::toResponseDTO);
    }

    @Override
    public List<PatientResponseDTO> findAllPatient() {

        return patientServiceRepository.findAll()
                .stream()
                .filter(item -> !item.getStatus().equals("INACTIVE"))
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
    @Transactional
    @Override
    public PatientResponseDTO updatePatient(UUID id, PatientRequestDTO request) {

        Patient patient = patientServiceRepository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException(
                        "Patient not found with ID: " + id
                ));

        String normalizedEmail = request.getEmail()
                .trim()
                .toLowerCase(Locale.ROOT);

        if (patientServiceRepository.existsByEmailIgnoreCase(normalizedEmail)
                && !patient.getEmail().equalsIgnoreCase(normalizedEmail)) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        patient.setFirstName(request.getFirstName());
        patient.setLastName(request.getLastName());
        patient.setEmail(normalizedEmail);
        patient.setDateOfBirth(request.getDateOfBirth());

//        No need to explicitly save it because of Hibernate dirty checking the change will be detected and will be save....
//        Patient updatedPatient = patientServiceRepository.save(patient);

        return PatientDTOMapper.toResponseDTO(patient);
    }
    @Override
    @Transactional
    public void deactivatePatient(UUID id) {

        Patient patient = patientServiceRepository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException(
                        "Patient not found with ID: " + id
                ));

        if ("INACTIVE".equals(patient.getStatus())) {
            return;
        }

        patient.setStatus("INACTIVE");
    }
}
