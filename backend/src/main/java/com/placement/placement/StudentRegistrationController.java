package com.placement.placement.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import com.placement.placement.Student;
import com.placement.placement.service.StudentService;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentRegistrationController {

    private final StudentService studentService;

    public StudentRegistrationController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerStudent(@RequestBody Student student) {

        try {
            Student savedStudent = studentService.registerStudent(student);

            savedStudent.setPassword(null);

            return ResponseEntity.ok(savedStudent);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    @PostMapping("/login")
    public ResponseEntity<?> loginStudent(@RequestBody Student student) {

        try {
            Student loggedInStudent = studentService.loginStudent(
                    student.getEmail(),
                    student.getPassword()
            );

            return ResponseEntity.ok(loggedInStudent);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    @PutMapping("/{studentId}/profile")
    public ResponseEntity<?> updateProfile(
            @PathVariable Integer studentId,
            @RequestBody Student student) {

        try {
            Student updatedStudent =
                    studentService.updateProfile(studentId, student);

            updatedStudent.setPassword(null);

            return ResponseEntity.ok(updatedStudent);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}