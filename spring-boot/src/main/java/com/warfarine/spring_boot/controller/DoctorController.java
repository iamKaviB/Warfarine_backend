package com.warfarine.spring_boot.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.warfarine.spring_boot.enums.Role;
import com.warfarine.spring_boot.model.AppUser;
import com.warfarine.spring_boot.model.DoctorProfile;
import com.warfarine.spring_boot.model.PatientProfile;
import com.warfarine.spring_boot.model.PatientRecord;
import com.warfarine.spring_boot.repo.DoctorProfileRepository;
import com.warfarine.spring_boot.repo.PatientProfileRepository;
import com.warfarine.spring_boot.repo.PatientRecordRepository;
import com.warfarine.spring_boot.repo.UserRepository;

@CrossOrigin("*")
@RestController
@RequestMapping("/doctor")
public class DoctorController {

    private final UserRepository userRepo;
    private final PatientProfileRepository patientRepo;
    private final PatientRecordRepository recordRepo;
    private final DoctorProfileRepository doctorRepo;
    private final BCryptPasswordEncoder encoder;

    public DoctorController(UserRepository userRepo,
                            PatientProfileRepository patientRepo,
                            PatientRecordRepository recordRepo,
                            DoctorProfileRepository doctorRepo,
                            BCryptPasswordEncoder encoder) {
        this.userRepo = userRepo;
        this.patientRepo = patientRepo;
        this.recordRepo = recordRepo;
        this.doctorRepo = doctorRepo;
        this.encoder = encoder;
    }

    // ===============================
    // CREATE PATIENT (DoctorProfile.id)
    // ===============================
    @PostMapping("/create-patient")
    public String createPatient(
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String fullName,
            @RequestParam String gender,
            @RequestParam String phone,
            @RequestParam String address,
            @RequestParam Long doctorId,
            @RequestParam String dob,
            @RequestParam String valveType
    ) {

        DoctorProfile doctor = doctorRepo.findByUserId(doctorId)
                .orElseThrow(() -> new RuntimeException("Invalid doctor ID"));

        if (userRepo.findByEmail(email).isPresent())
            return "Patient already exists";

        AppUser patientUser = new AppUser();
        patientUser.setEmail(email);
        patientUser.setPassword(encoder.encode(password));
        patientUser.setRole(Role.PATIENT);
        userRepo.save(patientUser);

        PatientProfile profile = new PatientProfile();
        profile.setFullName(fullName);
        profile.setGender(gender);
        profile.setPhoneNumber(phone);
        profile.setAddress(address);
        profile.setUser(patientUser);
        profile.setDoctor(doctor);
        profile.setDob(dob);
        profile.setValveType(valveType);

        patientRepo.save(profile);

        return "Patient created: " + fullName;
    }

    // ===============================
    // ADD PATIENT RECORD
    // ===============================
    @PostMapping("/add-record")
    public String addPatientRecord(@RequestParam Long patientId,
                                   @RequestParam Long doctorId,
                                   @RequestParam String inr,
                                   @RequestParam String dose,
                                   @RequestParam String notes) {

        PatientProfile patient = patientRepo.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Invalid patient ID"));

        DoctorProfile doctor = doctorRepo.findByUserId(doctorId)
                .orElseThrow(() -> new RuntimeException("Invalid doctor ID"));

        PatientRecord record = new PatientRecord();
        record.setPatient(patient);
        record.setDoctorProfile(doctor);
        record.setInr(inr);
        record.setDose(dose);
        record.setNotes(notes);
        record.setRecordDate(LocalDate.now());

        recordRepo.save(record);

        return "Record added successfully";
    }

    // ===============================
    // LIST PATIENTS BY DOCTOR
    // ===============================
    @GetMapping("/patients/{doctorId}")
    public List<PatientProfile> listPatients(@PathVariable Long doctorId) {

        DoctorProfile doc = doctorRepo.findByUserId(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        return patientRepo.findByDoctor_Id(doc.getId());
    }

    // ===============================
    // LIST RECORDS BY PATIENT
    // ===============================
    @GetMapping("/records/{patientId}")
    public List<PatientRecord> listRecords(@PathVariable Long patientId) {

        PatientProfile patient = patientRepo.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        return recordRepo.findByPatient(patient);
    }
}
