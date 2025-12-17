package com.warfarine.spring_boot.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Entity
@Data
public class DoctorProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String specialty;
    private String phoneNumber;
    private String clinicAddress;

    @JsonIgnore
    @OneToOne
    @JoinColumn(name = "user_id")
    private AppUser user;

    // List of patient records
    @JsonIgnore
    @OneToMany(mappedBy = "doctorProfile", cascade = CascadeType.ALL)
    private List<PatientRecord> patientRecords = new ArrayList<>();

    // getters & setters
}