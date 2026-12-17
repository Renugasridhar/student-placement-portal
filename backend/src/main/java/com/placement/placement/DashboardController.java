package com.placement.placement.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.placement.placement.StudentRepository;
import com.placement.placement.JobRepository;
import com.placement.placement.JobApplicationRepository;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    private final StudentRepository studentRepository;
    private final JobRepository jobRepository;
    private final JobApplicationRepository jobApplicationRepository;

    public DashboardController(
            StudentRepository studentRepository,
            JobRepository jobRepository,
            JobApplicationRepository jobApplicationRepository) {

        this.studentRepository = studentRepository;
        this.jobRepository = jobRepository;
        this.jobApplicationRepository =
                jobApplicationRepository;
    }

    // Get dashboard statistics
    @GetMapping("/stats")
    public Map<String, Long> getDashboardStats() {

        Map<String, Long> stats = new HashMap<>();

        stats.put(
                "totalStudents",
                studentRepository.count()
        );

        stats.put(
                "totalJobs",
                jobRepository.count()
        );

        stats.put(
                "totalApplications",
                jobApplicationRepository.count()
        );

        return stats;
    }
}