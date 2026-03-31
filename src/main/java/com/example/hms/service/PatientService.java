package com.example.hms.service;

import com.example.hms.dto.PatientDto;
import com.example.hms.entity.Patient;
import com.example.hms.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * PatientService - handles all patient CRUD business logic
 *
 * createPatient()  : maps DTO → entity, saves to DB
 * getAllPatients()  : fetches all from DB, maps entity → DTO
 * getPatientById() : finds by ID, throws if not found
 * updatePatient()  : finds by ID, updates fields, saves
 * deletePatient()  : finds by ID, deletes record
 */
@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    // ─── Create Patient ──────────────────────────────────────────────────────

    public PatientDto createPatient(PatientDto dto) {
        // Map DTO to entity
        Patient patient = Patient.builder()
                .name(dto.getName())
                .age(dto.getAge())
                .gender(dto.getGender())
                .disease(dto.getDisease())
                .address(dto.getAddress())
                .phoneNumber(dto.getPhoneNumber())
                .build();

        // Save to database
        Patient saved = patientRepository.save(patient);

        // Return as DTO
        return mapToDto(saved);
    }

    // ─── Get All Patients ────────────────────────────────────────────────────

    public List<PatientDto> getAllPatients() {
        return patientRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    // ─── Get Patient By ID ───────────────────────────────────────────────────

    public PatientDto getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Patient not found with id: " + id));
        return mapToDto(patient);
    }

    // ─── Update Patient ──────────────────────────────────────────────────────

    public PatientDto updatePatient(Long id, PatientDto dto) {
        // Find existing patient - throw if not found
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Patient not found with id: " + id));

        // Update fields from DTO
        patient.setName(dto.getName());
        patient.setAge(dto.getAge());
        patient.setGender(dto.getGender());
        patient.setDisease(dto.getDisease());
        patient.setAddress(dto.getAddress());
        patient.setPhoneNumber(dto.getPhoneNumber());

        // Save updated patient
        Patient updated = patientRepository.save(patient);
        return mapToDto(updated);
    }

    // ─── Delete Patient ──────────────────────────────────────────────────────

    public String deletePatient(Long id) {
        // Verify patient exists before deleting
        patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Patient not found with id: " + id));
        patientRepository.deleteById(id);
        return "Patient with id " + id + " deleted successfully";
    }

    // ─── Helper: Map Entity → DTO ────────────────────────────────────────────

    private PatientDto mapToDto(Patient patient) {
        return PatientDto.builder()
                .id(patient.getId())
                .name(patient.getName())
                .age(patient.getAge())
                .gender(patient.getGender())
                .disease(patient.getDisease())
                .address(patient.getAddress())
                .phoneNumber(patient.getPhoneNumber())
                .build();
    }
}
