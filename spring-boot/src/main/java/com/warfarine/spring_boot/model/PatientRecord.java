package com.warfarine.spring_boot.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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

    private String inr;
    private String dose;
    private LocalDate recordDate;

    // optional fields for future extensions
    private String notes;
    private String prescription;

    // getters & setters
}
