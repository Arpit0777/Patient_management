
package com.pm.patientservice.controller;

import com.pm.patientservice.dto.PageResponse;
import com.pm.patientservice.dto.PatientRequestDTO;
import com.pm.patientservice.dto.PatientResponseDTO;
import com.pm.patientservice.service.PatientService;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@RestController
@RequestMapping("/patients")
public class PatientController {

    private final PatientService patientService;

    private static final Set<String> ALLOWED_SORT_FIELDS =
            Set.of("firstName", "lastName", "email", "createdAt");

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

//    implemented Pagination
@GetMapping
public ResponseEntity<PageResponse<PatientResponseDTO>>
getPatients(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(defaultValue = "createdAt") String sortBy,
        @RequestParam(defaultValue = "desc") String direction) {

    if (page < 0 || size < 1 || size > 100) {
        throw new IllegalArgumentException(
                "Invalid pagination parameters");
    }

    if (!ALLOWED_SORT_FIELDS.contains(sortBy)) {
        throw new IllegalArgumentException(
                "Invalid sort field");
    }

    Sort.Direction sortDirection;

    try {
        sortDirection = Sort.Direction.fromString(direction);
    } catch (IllegalArgumentException exception) {
        throw new IllegalArgumentException(
                "Direction must be asc or desc");
    }

    Pageable pageable = PageRequest.of(
            page,
            size,
            Sort.by(sortDirection, sortBy)
                    .and(Sort.by(Sort.Direction.ASC, "id"))
    );

    Page<PatientResponseDTO> result =
            patientService.findAllPatients(pageable);

    return ResponseEntity.ok(PageResponse.from(result));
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

    @PutMapping("/{id}")
    public ResponseEntity<PatientResponseDTO> updatePatient(
            @PathVariable UUID id,
            @Valid @RequestBody PatientRequestDTO request) {

        PatientResponseDTO response = patientService.updatePatient(id, request);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity remove(@PathVariable UUID id){
        patientService.deactivatePatient(id);

        return ResponseEntity.noContent().build();
    }
}
