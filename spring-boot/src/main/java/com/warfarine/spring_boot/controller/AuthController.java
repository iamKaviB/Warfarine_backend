package com.warfarine.spring_boot.controller;

import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.warfarine.spring_boot.dto.LoginRequest;
import com.warfarine.spring_boot.dto.LoginResponse;
import com.warfarine.spring_boot.enums.Role;
import com.warfarine.spring_boot.model.AppUser;
import com.warfarine.spring_boot.repo.UserRepository;


@CrossOrigin("*")
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository repo;
    private final BCryptPasswordEncoder encoder;

    public AuthController(UserRepository repo, BCryptPasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    @PostMapping("/signup")
    public String signup(@RequestParam String email,
                         @RequestParam String password,
                         @RequestParam Role role) {

        AppUser user = new AppUser();
        user.setEmail(email);
        user.setPassword(encoder.encode(password));
        user.setRole(role);

        repo.save(user);

        return "User registered as " + role;
    }


    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
    
        Optional<AppUser> userOpt = repo.findByEmail(request.email);
        LoginResponse response = new LoginResponse();
    
        // If user not found
        if (userOpt.isEmpty()) {
            response.setMsg("User not found");
            return ResponseEntity.status(404).body(response);
        }
    
        AppUser user = userOpt.get();
        // If password incorrect
        if (!encoder.matches(request.password, user.getPassword())) {
            response.setMsg("Invalid password");
            return ResponseEntity.status(401).body(response);
        }
        // Success
        response.setMsg("Login successful");
        response.setUserId(user.getId());
        response.setRole(user.getRole().toString());
    
        return ResponseEntity.ok(response);
    }
    
}
