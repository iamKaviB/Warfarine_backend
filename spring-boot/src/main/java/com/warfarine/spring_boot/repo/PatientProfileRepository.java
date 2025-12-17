package com.warfarine.spring_boot.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.warfarine.spring_boot.model.DoctorProfile;
import com.warfarine.spring_boot.model.PatientProfile;

public interface PatientProfileRepository extends JpaRepository<PatientProfile, Long> {

    List<PatientProfile> findByDoctor_Id(Long doctorId);

    List<PatientProfile> findByDoctor(DoctorProfile doctor);
}


