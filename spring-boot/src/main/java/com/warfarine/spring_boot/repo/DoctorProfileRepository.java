package com.warfarine.spring_boot.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.warfarine.spring_boot.model.DoctorProfile;

public interface DoctorProfileRepository extends JpaRepository<DoctorProfile, Long> {

    @Query("SELECT d FROM DoctorProfile d WHERE d.user.id = :userId")
    Optional<DoctorProfile> findByUserId(@Param("userId") Long userId);
    
}
