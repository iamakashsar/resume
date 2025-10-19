package com.example.resumeecosystem.service;

import com.example.resumeecosystem.model.User;
import com.example.resumeecosystem.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepo;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public User register(String name, String email, String rawPassword) {
        if (userRepo.findByEmail(email).isPresent()) {
            throw new RuntimeException("Email already exists");
        }
        String hashed = passwordEncoder.encode(rawPassword);
        User u = new User(email, hashed, name);
        return userRepo.save(u);
    }

    public Optional<User> findByEmail(String email) { return userRepo.findByEmail(email); }

    public boolean checkPassword(User user, String rawPassword) {
        return passwordEncoder.matches(rawPassword, user.getPassword());
    }

    public Optional<User> findById(Long id) { return userRepo.findById(id); }
}