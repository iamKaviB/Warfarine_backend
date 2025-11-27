package com.warfarine.spring_boot.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.warfarine.spring_boot.model.DoctorProfile;

public interface DoctorProfileRepository extends JpaRepository<DoctorProfile, Long> {
    
}
