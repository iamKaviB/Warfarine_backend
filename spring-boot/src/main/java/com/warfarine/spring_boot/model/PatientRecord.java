package com.warfarine.spring_boot.model;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class PatientRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "doctor_profile_id")
    private DoctorProfile doctorProfile;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private PatientProfile patient;

    private String diagnosis;
    private String treatment;
    private LocalDate recordDate;

    // optional fields for future extensions
    private String notes;
    private String prescription;

    // getters & setters
}
