package com.warfarine.spring_boot.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.warfarine.spring_boot.model.AppUser;
import java.util.Optional;

public interface UserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByEmail(String email);
}
