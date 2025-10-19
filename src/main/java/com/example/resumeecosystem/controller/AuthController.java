package com.example.resumeecosystem.controller;

import com.example.resumeecosystem.config.JwtUtil;
import com.example.resumeecosystem.dto.*;
import com.example.resumeecosystem.model.User;
import com.example.resumeecosystem.repository.UserRepository;
import com.example.resumeecosystem.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;

    public AuthController(UserService userService, JwtUtil jwtUtil, UserRepository userRepository) {
        this.userService = userService; this.jwtUtil = jwtUtil; this.userRepository = userRepository;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest req) {
        try {
            User u = userService.register(req.getName(), req.getEmail(), req.getPassword());
            String token = jwtUtil.generateToken(u.getEmail());
            return ResponseEntity.ok(new AuthResponse(token));
        } catch (Exception ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
        Optional<User> u = userService.findByEmail(req.getEmail());
        if (u.isPresent() && userService.checkPassword(u.get(), req.getPassword())) {
            String token = jwtUtil.generateToken(u.get().getEmail());
            return ResponseEntity.ok(new AuthResponse(token));
        }
        return ResponseEntity.status(401).body("Invalid credentials");
    }
}
