package com.example.resumeecosystem.controller;

import com.example.resumeecosystem.dto.AchievementDto;
import com.example.resumeecosystem.model.*;
import com.example.resumeecosystem.service.ResumeService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/achievements")
public class AchievementController {
    private final ResumeService resumeService;

    public AchievementController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    @PostMapping("/add")
    public ResponseEntity<?> addAchievement(@AuthenticationPrincipal Object principal, @RequestBody AchievementDto dto) {
        if (principal == null) return ResponseEntity.status(401).body("Unauthorized");
        User user = (User) principal;

        Achievement a = new Achievement();
        a.setType(Achievement.AchievementType.valueOf(dto.type));
        a.setTitle(dto.title);
        a.setOrganization(dto.organization);
        a.setDescription(dto.description);
        a.setVerified(dto.verified);
        if (dto.date != null && !dto.date.isEmpty()) {
            a.setDate(LocalDate.parse(dto.date));
        }
        Achievement saved = resumeService.addAchievement(user, a);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/me")
    public ResponseEntity<?> myAchievements(@AuthenticationPrincipal Object principal) {
        if (principal == null) return ResponseEntity.status(401).body("Unauthorized");
        User user = (User) principal;
        List<Achievement> list = resumeService.getAchievements(user);
        return ResponseEntity.ok(list);
    }
}

