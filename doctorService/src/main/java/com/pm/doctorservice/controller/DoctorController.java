package com.pm.doctorservice.controller;

import com.pm.doctorservice.dto.DoctorRequestDTO;
import com.pm.doctorservice.dto.DoctorResponseDTO;
import com.pm.doctorservice.dto.DoctorUpdateRequestDTO;
import com.pm.doctorservice.model.Specialization;
import com.pm.doctorservice.service.DoctorService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.domain.Sort;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @PostMapping
    public ResponseEntity<DoctorResponseDTO> createDoctor(
            @Valid @RequestBody DoctorRequestDTO request
    ) {

        DoctorResponseDTO response =
                doctorService.createDoctor(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoctorResponseDTO> getDoctorById(
            @PathVariable UUID id
    ) {

        return ResponseEntity.ok(
                doctorService.getDoctorById(id)
        );
    }

    @GetMapping
    public ResponseEntity<Page<DoctorResponseDTO>> getAllDoctors(
            @RequestParam(required = false)
            Specialization specialization,

            @PageableDefault(
                    size = 20,
                    sort = "lastName",
                    direction = Sort.Direction.ASC
            )
            Pageable pageable
    ) {

        return ResponseEntity.ok(
                doctorService.getAllDoctors(specialization, pageable)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<DoctorResponseDTO> updateDoctor(
            @PathVariable UUID id,
            @Valid @RequestBody DoctorUpdateRequestDTO request
    ) {

        return ResponseEntity.ok(
                doctorService.updateDoctor(id, request)
        );
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<DoctorResponseDTO> deactivateDoctor(
            @PathVariable UUID id
    ) {

        return ResponseEntity.ok(
                doctorService.deactivateDoctor(id)
        );
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<DoctorResponseDTO> activateDoctor(
            @PathVariable UUID id
    ) {

        return ResponseEntity.ok(
                doctorService.activateDoctor(id)
        );
    }
}