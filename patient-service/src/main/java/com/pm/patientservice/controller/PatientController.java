
package com.pm.patientservice.controller;

import com.pm.patientservice.dto.PatientRequestDTO;
import com.pm.patientservice.dto.PatientResponseDTO;
import com.pm.patientservice.service.PatientService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping
    public ResponseEntity<List<PatientResponseDTO>> getPatients() {

        List<PatientResponseDTO> response =
                patientService.findAllPatient();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PatientResponseDTO> getPatientById(
            @PathVariable UUID id) {

        PatientResponseDTO response = patientService.findPatientById(id);

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<PatientResponseDTO> save(
            @Valid @RequestBody PatientRequestDTO patientDTO) {

        PatientResponseDTO response =
                patientService.savePatient(patientDTO);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }
}
