package com.example.resumeecosystem.service;

import com.example.resumeecosystem.model.*;
import com.example.resumeecosystem.repository.*;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.*;

@Service
public class ResumeService {
    private final ResumeRepository resumeRepo;
    private final AchievementRepository achRepo;

    public ResumeService(ResumeRepository resumeRepo, AchievementRepository achRepo) {
        this.resumeRepo = resumeRepo; this.achRepo = achRepo;
    }

    public Resume getOrCreateResumeForUser(User user) {
        return resumeRepo.findByUser(user).orElseGet(() -> {
            Resume r = new Resume(user);
            r.setHeadline("");
            r.setSummary("");
            return resumeRepo.save(r);
        });
    }

    public Resume updateResume(User user, String headline, String summary) {
        Resume r = getOrCreateResumeForUser(user);
        r.setHeadline(headline);
        r.setSummary(summary);
        r.setUpdatedAt(Instant.now());
        return resumeRepo.save(r);
    }

    public Achievement addAchievement(User user, Achievement achievement) {
        Resume r = getOrCreateResumeForUser(user);
        achievement.setResume(r);
        r.getAchievements().add(achievement);
        r.setUpdatedAt(Instant.now());
        achRepo.save(achievement);
        resumeRepo.save(r);
        return achievement;
    }

    public List<Achievement> getAchievements(User user) {
        Resume r = getOrCreateResumeForUser(user);
        return achRepo.findByResume(r);
    }

    public Optional<Resume> getResumeByUser(User user) {
        return resumeRepo.findByUser(user);
    }
}