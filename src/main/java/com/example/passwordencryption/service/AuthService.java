package com.example.passwordencryption.service;

import com.example.passwordencryption.dto.RegisterRequest;
import com.example.passwordencryption.model.AppUser;
import com.example.passwordencryption.repository.AppUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(AppUserRepository appUserRepository, PasswordEncoder passwordEncoder) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean register(RegisterRequest request) {
        if (appUserRepository.existsByUsername(request.getUsername())) {
            return false;
        }

        AppUser user = new AppUser();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER");

        appUserRepository.save(user);
        return true;
    }
}
