package com.example.resumeecosystem.controller;

import com.example.resumeecosystem.model.Resume;
import com.example.resumeecosystem.model.User;
import com.example.resumeecosystem.service.ResumeService;
import com.example.resumeecosystem.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/resume")
public class ResumeController {
    private final ResumeService resumeService;
    private final UserService userService;

    public ResumeController(ResumeService resumeService, UserService userService) {
        this.resumeService = resumeService; this.userService = userService;
    }

    @PostMapping("/update")
    public ResponseEntity<?> updateResume(@AuthenticationPrincipal Object principal, @RequestBody Resume rbody) {
        if (principal == null) return ResponseEntity.status(401).body("Unauthorized");
        User user = (User) principal;
        Resume updated = resumeService.updateResume(user, rbody.getHeadline(), rbody.getSummary());
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/me")
    public ResponseEntity<?> myResume(@AuthenticationPrincipal Object principal) {
        if (principal == null) return ResponseEntity.status(401).body("Unauthorized");
        User user = (User) principal;
        Optional<Resume> r = resumeService.getResumeByUser(user);
        return r.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.ok(resumeService.getOrCreateResumeForUser(user)));
    }
}

