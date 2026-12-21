package com.pm.doctorservice.service;

import com.pm.doctorservice.dto.DoctorRequestDTO;
import com.pm.doctorservice.dto.DoctorResponseDTO;
import com.pm.doctorservice.dto.DoctorUpdateRequestDTO;
import com.pm.doctorservice.model.Doctor;
import com.pm.doctorservice.model.Specialization;
import com.pm.doctorservice.exception.DoctorNotFoundException;
import com.pm.doctorservice.exception.DuplicateDoctorException;
import com.pm.doctorservice.mapper.DoctorMapper;
import com.pm.doctorservice.repository.DoctorRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @Transactional
    public DoctorResponseDTO createDoctor(DoctorRequestDTO request) {

        validateUniqueFields(request);

        Doctor doctor = DoctorMapper.toEntity(request);

        Doctor savedDoctor = doctorRepository.save(doctor);

        return DoctorMapper.toResponseDTO(savedDoctor);
    }

    public DoctorResponseDTO getDoctorById(UUID id) {

        Doctor doctor = doctorRepository
                .findByIdAndActiveTrue(id)
                .orElseThrow(() -> new DoctorNotFoundException(id));

        return DoctorMapper.toResponseDTO(doctor);
    }

    public Page<DoctorResponseDTO> getAllDoctors(
            Specialization specialization,
            Pageable pageable
    ) {

        Page<Doctor> doctors;

        if (specialization == null) {
            doctors = doctorRepository.findAllByActiveTrue(pageable);
        } else {
            doctors = doctorRepository
                    .findAllByActiveTrueAndSpecialization(
                            specialization,
                            pageable
                    );
        }

        return doctors.map(DoctorMapper::toResponseDTO);
    }

    @Transactional
    public DoctorResponseDTO updateDoctor(
            UUID id,
            DoctorUpdateRequestDTO request
    ) {

        Doctor doctor = doctorRepository
                .findByIdAndActiveTrue(id)
                .orElseThrow(() -> new DoctorNotFoundException(id));

        doctor.updateProfile(
                request.firstName().trim(),
                request.lastName().trim(),
                request.phone() == null || request.phone().isBlank()
                        ? null
                        : request.phone().trim(),
                request.specialization(),
                request.consultationFee()
        );

        Doctor updatedDoctor = doctorRepository.save(doctor);

        return DoctorMapper.toResponseDTO(updatedDoctor);
    }

    @Transactional
    public DoctorResponseDTO deactivateDoctor(UUID id) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new DoctorNotFoundException(id));

        doctor.deactivate();

        return DoctorMapper.toResponseDTO(
                doctorRepository.save(doctor)
        );
    }

    @Transactional
    public DoctorResponseDTO activateDoctor(UUID id) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new DoctorNotFoundException(id));

        doctor.activate();

        return DoctorMapper.toResponseDTO(
                doctorRepository.save(doctor)
        );
    }

    private void validateUniqueFields(DoctorRequestDTO request) {

        String email = request.email().trim().toLowerCase();
        String licenseNumber = request.licenseNumber().trim().toUpperCase();

        if (doctorRepository.existsByEmailIgnoreCase(email)) {
            throw new DuplicateDoctorException(
                    "A doctor with this email already exists"
            );
        }

        if (doctorRepository.existsByLicenseNumberIgnoreCase(licenseNumber)) {
            throw new DuplicateDoctorException(
                    "A doctor with this license number already exists"
            );
        }
    }
}