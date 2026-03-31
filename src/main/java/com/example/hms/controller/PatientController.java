package com.example.hms.controller;

import com.example.hms.dto.PatientDto;
import com.example.hms.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * PatientController - handles all patient CRUD APIs
 *
 * ALL endpoints require JWT Bearer token in Authorization header
 * (configured in SecurityConfig - /api/patients/** is secured)
 *
 * POST   /api/patients        → add patient
 * GET    /api/patients        → get all patients
 * GET    /api/patients/{id}   → get patient by id
 * PUT    /api/patients/{id}   → update patient
 * DELETE /api/patients/{id}   → delete patient
 *
 * Authorization header format:
 * Authorization: Bearer <your_jwt_token>
 */
@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    /**
     * Add a new patient
     * POST /api/patients
     * Requires: Authorization: Bearer <token>
     *
     * Request:
     * {
     *   "name": "Rahul Kumar",
     *   "age": 27,
     *   "gender": "Male",
     *   "disease": "Fever",
     *   "address": "Chennai",
     *   "phoneNumber": "9876543210"
     * }
     */
    @PostMapping
    public ResponseEntity<PatientDto> addPatient(
            @Valid @RequestBody PatientDto patientDto) {
        PatientDto created = patientService.createPatient(patientDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Get all patients
     * GET /api/patients
     * Requires: Authorization: Bearer <token>
     */
    @GetMapping
    public ResponseEntity<List<PatientDto>> getAllPatients() {
        List<PatientDto> patients = patientService.getAllPatients();
        return ResponseEntity.ok(patients);
    }

    /**
     * Get patient by ID
     * GET /api/patients/{id}
     * Requires: Authorization: Bearer <token>
     */
    @GetMapping("/{id}")
    public ResponseEntity<PatientDto> getPatientById(@PathVariable Long id) {
        PatientDto patient = patientService.getPatientById(id);
        return ResponseEntity.ok(patient);
    }

    /**
     * Update patient by ID
     * PUT /api/patients/{id}
     * Requires: Authorization: Bearer <token>
     *
     * Request:
     * {
     *   "name": "Rahul Kumar",
     *   "age": 28,
     *   "gender": "Male",
     *   "disease": "Viral Fever",
     *   "address": "Chennai",
     *   "phoneNumber": "9876543210"
     * }
     */
    @PutMapping("/{id}")
    public ResponseEntity<PatientDto> updatePatient(
            @PathVariable Long id,
            @Valid @RequestBody PatientDto patientDto) {
        PatientDto updated = patientService.updatePatient(id, patientDto);
        return ResponseEntity.ok(updated);
    }

    /**
     * Delete patient by ID
     * DELETE /api/patients/{id}
     * Requires: Authorization: Bearer <token>
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePatient(@PathVariable Long id) {
        String message = patientService.deletePatient(id);
        return ResponseEntity.ok(message);
    }
}
