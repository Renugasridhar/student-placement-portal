
package com.placement.placement.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.placement.placement.Job;
import com.placement.placement.service.JobService;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "*")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }


    // Get all available jobs
    @GetMapping
    public List<Job> getAllJobs() {
        return jobService.getAllJobs();
    }


    // Add a new job
    @PostMapping
    public ResponseEntity<Job> addJob(
            @RequestBody Job job) {

        Job savedJob = jobService.addJob(job);

        return ResponseEntity.ok(savedJob);
    }


    // Update a job
    @PutMapping("/{jobId}")
    public ResponseEntity<?> updateJob(
            @PathVariable Integer jobId,
            @RequestBody Job job) {

        try {

            Job updatedJob =
                    jobService.updateJob(jobId, job);

            return ResponseEntity.ok(updatedJob);

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }


    // Delete a job
    @DeleteMapping("/{jobId}")
    public ResponseEntity<?> deleteJob(
            @PathVariable Integer jobId) {

        try {

            jobService.deleteJob(jobId);

            return ResponseEntity.ok(
                    "Job deleted successfully!"
            );

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
}
