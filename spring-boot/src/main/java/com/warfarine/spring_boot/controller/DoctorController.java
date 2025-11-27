package com.warfarine.spring_boot.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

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

    public DoctorController(UserRepository userRepo, PatientProfileRepository patientRepo,
                            PatientRecordRepository recordRepo, DoctorProfileRepository doctorRepo,
                            BCryptPasswordEncoder encoder) {
        this.userRepo = userRepo;
        this.patientRepo = patientRepo;
        this.recordRepo = recordRepo;
        this.doctorRepo = doctorRepo;
        this.encoder = encoder;
    }

    // Create Patient + Profile
    @PostMapping("/create-patient")
    public String createPatient(@RequestParam String email,
                                @RequestParam String password,
                                @RequestParam String fullName,
                                @RequestParam String gender,
                                @RequestParam String phone,
                                @RequestParam String address,
                                @RequestParam Long doctorId) {

        Optional<DoctorProfile> doctorOpt = doctorRepo.findById(doctorId);
        if(doctorOpt.isEmpty()) return "Invalid doctor ID";

        if(userRepo.findByEmail(email).isPresent()) return "Patient already exists";

        AppUser patientUser = new AppUser();
        patientUser.setEmail(email);
        patientUser.setPassword(encoder.encode(password));
        patientUser.setRole(Role.PATIENT);
        patientUser.setDoctor(doctorOpt.get().getUser());

        userRepo.save(patientUser);

        PatientProfile profile = new PatientProfile();
        profile.setFullName(fullName);
        profile.setGender(gender);
        profile.setPhoneNumber(phone);
        profile.setAddress(address);
        profile.setUser(patientUser);

        patientRepo.save(profile);

        return "Patient created: " + fullName;
    }

    // Add Patient Record
    @PostMapping("/add-record")
    public String addPatientRecord(@RequestParam Long patientId,
                                   @RequestParam Long doctorId,
                                   @RequestParam String diagnosis,
                                   @RequestParam String treatment,
                                   @RequestParam String notes) {

        Optional<PatientProfile> patientOpt = patientRepo.findById(patientId);
        Optional<DoctorProfile> doctorOpt = doctorRepo.findById(doctorId);

        if(patientOpt.isEmpty() || doctorOpt.isEmpty()) return "Invalid IDs";

        PatientRecord record = new PatientRecord();
        record.setPatient(patientOpt.get());
        record.setDoctorProfile(doctorOpt.get());
        record.setDiagnosis(diagnosis);
        record.setTreatment(treatment);
        record.setNotes(notes);
        record.setRecordDate(LocalDate.now());

        recordRepo.save(record);

        return "Record added for patient: ";
    }

    @GetMapping("/patients/{doctorId}")
    public List<PatientProfile> listPatients(@PathVariable Long doctorId) {
        Optional<DoctorProfile> doctorOpt = doctorRepo.findById(doctorId);
        if(doctorOpt.isEmpty()) return List.of();
        return patientRepo.findByDoctor(doctorOpt.get());
    }

    @GetMapping("/records/{patientId}")
    public List<PatientRecord> listRecords(@PathVariable Long patientId) {
        Optional<PatientProfile> patientOpt = patientRepo.findById(patientId);
        if(patientOpt.isEmpty()) return List.of();
        return recordRepo.findByPatient(patientOpt.get());
    }
}