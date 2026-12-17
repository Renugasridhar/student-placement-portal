
package com.placement.placement.controller;
import org.springframework.web.bind.annotation.PutMapping;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.placement.placement.JobApplication;
import com.placement.placement.service.JobApplicationService;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "*")
public class JobApplicationController {

    private final JobApplicationService applicationService;

    public JobApplicationController(
            JobApplicationService applicationService) {

        this.applicationService = applicationService;
    }

    // Student applies for a job
    @PostMapping
    public ResponseEntity<?> applyForJob(
            @RequestParam Integer studentId,
            @RequestParam Integer jobId) {

        try {
            JobApplication application =
                    applicationService.applyForJob(studentId, jobId);

            return ResponseEntity.ok(application);

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    // Get applications for one student
    @GetMapping("/student/{studentId}")
    public List<JobApplication> getStudentApplications(
            @PathVariable Integer studentId) {

        return applicationService
                .getApplicationsByStudent(studentId);
    }

    // Admin gets all job applications
    @GetMapping
    public List<JobApplication> getAllApplications() {

        return applicationService.getAllApplications();
    }
    
 // Admin updates application status
 @PutMapping("/{applicationId}/status")
 public ResponseEntity<?> updateApplicationStatus(
         @PathVariable Integer applicationId,
         @RequestParam String status) {

     try {
         JobApplication updatedApplication =
                 applicationService.updateApplicationStatus(
                         applicationId,
                         status
                 );

         return ResponseEntity.ok(updatedApplication);

     } catch (RuntimeException e) {

         return ResponseEntity.badRequest()
                 .body(e.getMessage());
     }
 }
 
}
