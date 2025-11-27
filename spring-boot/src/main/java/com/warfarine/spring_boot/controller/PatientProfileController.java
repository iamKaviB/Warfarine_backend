package com.warfarine.spring_boot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.warfarine.spring_boot.model.DoctorProfile;
import com.warfarine.spring_boot.model.PatientProfile;
import com.warfarine.spring_boot.repo.PatientProfileRepository;


@CrossOrigin("*")
@RestController
@RequestMapping("/api/patient")
public class PatientProfileController {

    @Autowired
    private PatientProfileRepository patientRepo;

    // Only doctors can view all their patients
    @GetMapping("/by-doctor/{doctorId}")
    @PreAuthorize("hasRole('DOCTOR') or hasRole('ADMIN')")
    public List<PatientProfile> getPatientsByDoctor(@PathVariable Long doctorId) {
        DoctorProfile doctor = new DoctorProfile();
        doctor.setId(doctorId);
        return patientRepo.findByDoctor(doctor);
    }

    // Only admin can create patient profiles
    @PostMapping("/")
    @PreAuthorize("hasRole('DOCTOR') or hasRole('ADMIN')")
    public PatientProfile createPatient(@RequestBody PatientProfile patient) {
        return patientRepo.save(patient);
    }

    // Patient can view their own profile
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('PATIENT')")
    public PatientProfile getPatient(@PathVariable Long id) {
        return patientRepo.findById(id).orElse(null);
    }
}