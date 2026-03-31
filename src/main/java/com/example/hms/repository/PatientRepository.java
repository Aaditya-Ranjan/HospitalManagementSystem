package com.example.hms.repository;

import com.example.hms.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * PatientRepository - database access for Patient entity
 * JpaRepository provides: save, findAll, findById, deleteById out of the box
 */
@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    // JpaRepository provides all CRUD methods needed:
    // save(patient)        -> add/update
    // findAll()            -> get all patients
    // findById(id)         -> get patient by id
    // deleteById(id)       -> delete patient
}
