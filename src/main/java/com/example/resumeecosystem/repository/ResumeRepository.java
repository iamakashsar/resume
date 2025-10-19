package com.example.resumeecosystem.repository;



import com.example.resumeecosystem.model.Resume;
import com.example.resumeecosystem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ResumeRepository extends JpaRepository<Resume, Long> {
    Optional<Resume> findByUser(User user);
}

