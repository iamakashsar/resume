package com.example.resumeecosystem.repository;

import com.example.resumeecosystem.model.Achievement;
import com.example.resumeecosystem.model.Resume;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AchievementRepository extends JpaRepository<Achievement, Long> {
    List<Achievement> findByResume(Resume resume);
}
