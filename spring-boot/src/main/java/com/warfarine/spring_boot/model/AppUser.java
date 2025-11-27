package com.warfarine.spring_boot.model;

import java.util.ArrayList;
import java.util.List;

import com.warfarine.spring_boot.enums.Role;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "users")
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    // Relationships
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private DoctorProfile doctorProfile;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private PatientProfile patientProfile;

    // For patients: link to doctor
    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private AppUser doctor;

    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL)
    private List<AppUser> patients = new ArrayList<>();
}