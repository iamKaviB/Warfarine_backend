package com.warfarine.spring_boot.controller;

import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.warfarine.spring_boot.enums.Role;
import com.warfarine.spring_boot.model.AppUser;
import com.warfarine.spring_boot.model.DoctorProfile;
import com.warfarine.spring_boot.repo.DoctorProfileRepository;
import com.warfarine.spring_boot.repo.UserRepository;

@CrossOrigin("*")
@RestController
@RequestMapping("/admin")
public class AdminController {

    private final UserRepository userRepo;
    private final BCryptPasswordEncoder encoder;
    private final DoctorProfileRepository doctorRepo;

    public AdminController(UserRepository userRepo, BCryptPasswordEncoder encoder,
                           DoctorProfileRepository doctorRepo) {
        this.userRepo = userRepo;
        this.encoder = encoder;
        this.doctorRepo = doctorRepo;
    }

    // Create Doctor + Profile
    @PostMapping("/create-doctor")
    public String createDoctor(@RequestParam String email,
                               @RequestParam String password,
                               @RequestParam String fullName,
                               @RequestParam String specialty,
                               @RequestParam String phone,
                               @RequestParam String clinicAddress) {

        if(userRepo.findByEmail(email).isPresent())
            return "Doctor already exists";

        AppUser doctorUser = new AppUser();
        doctorUser.setEmail(email);
        doctorUser.setPassword(encoder.encode(password));
        doctorUser.setRole(Role.DOCTOR);

        userRepo.save(doctorUser);

        DoctorProfile profile = new DoctorProfile();
        profile.setFullName(fullName);
        profile.setSpecialty(specialty);
        profile.setPhoneNumber(phone);
        profile.setClinicAddress(clinicAddress);
        profile.setUser(doctorUser);

        doctorRepo.save(profile);

        return "Doctor created: " + fullName;
    }

    @GetMapping("/doctors")
    public List<DoctorProfile> listDoctors() {
        return doctorRepo.findAll();
    }
}