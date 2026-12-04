package com.pm.patientservice.service;

import com.pm.patientservice.dto.PatientRequestDTO;import com.pm.patientservice.dto.PatientResponseDTO;
import com.pm.patientservice.exception.EmaiilValidationException;import com.pm.patientservice.mapper.PatientDTOMapper;import com.pm.patientservice.model.Patient;import com.pm.patientservice.repository.PatientServiceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientServiceImplementation implements PatientService {

    private PatientServiceRepository patientServiceRepository;

    public PatientServiceImplementation(PatientServiceRepository patientServiceRepository) {
        this.patientServiceRepository = patientServiceRepository;
    }

    @Override
    public List<PatientResponseDTO> findAllPatient() {
        List<Patient> patients = patientServiceRepository.findAll();
        List<PatientResponseDTO> responseDTOS = patients.stream().map(item -> PatientDTOMapper.convertTODTO(item)).toList();
        return responseDTOS;
    }

    @Override
    public PatientResponseDTO savePatient(PatientRequestDTO patientDTO) {
        if(patientServiceRepository.existsByEmail(patientDTO.getEmail())){
            throw new EmaiilValidationException("Email Already Exists");
        }
       Patient patient =  patientServiceRepository.save(PatientDTOMapper.convertTOModel(patientDTO));
       return PatientDTOMapper.convertTODTO(patient);
    }
}
