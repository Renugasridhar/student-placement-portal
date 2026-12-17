
package com.placement.placement;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface JobApplicationRepository
        extends JpaRepository<JobApplication, Integer> {

    // Find applications of a student
    List<JobApplication> findByStudentStudentId(Integer studentId);


    // Check whether a student already applied for a job
    boolean existsByStudentStudentIdAndJobJobId(
            Integer studentId,
            Integer jobId
    );


    // Delete all applications related to a job
    void deleteByJobJobId(Integer jobId);
}
