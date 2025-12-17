package com.warfarine.spring_boot.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.warfarine.spring_boot.model.DoctorProfile;
import com.warfarine.spring_boot.model.PatientProfile;
import com.warfarine.spring_boot.repo.DoctorProfileRepository;
import com.warfarine.spring_boot.repo.PatientProfileRepository;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/patient")
public class PatientProfileController {

    private final PatientProfileRepository patientRepo;
    private final DoctorProfileRepository doctorRepo;

    public PatientProfileController(PatientProfileRepository patientRepo,
                                    DoctorProfileRepository doctorRepo) {
        this.patientRepo = patientRepo;
        this.doctorRepo = doctorRepo;
    }

    // ===============================
    // GET PATIENTS BY DOCTOR
    // ===============================
    @GetMapping("/by-doctor/{doctorId}")
    @PreAuthorize("hasRole('DOCTOR') or hasRole('ADMIN')")
    public List<PatientProfile> getPatientsByDoctor(@PathVariable Long doctorId) {

        DoctorProfile doctor = doctorRepo.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        return patientRepo.findByDoctor(doctor);
    }

    // ===============================
    // PATIENT VIEW OWN PROFILE
    // ===============================
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('PATIENT')")
    public PatientProfile getPatient(@PathVariable Long id) {
        return patientRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
    }
}
