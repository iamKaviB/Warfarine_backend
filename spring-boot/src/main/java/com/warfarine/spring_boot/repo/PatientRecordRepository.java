package com.warfarine.spring_boot.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.warfarine.spring_boot.model.PatientProfile;
import com.warfarine.spring_boot.model.PatientRecord;

public interface PatientRecordRepository extends JpaRepository<PatientRecord, Long> {
    List<PatientRecord> findByPatient(PatientProfile patient);
}
