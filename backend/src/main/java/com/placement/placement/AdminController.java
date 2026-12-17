
package com.placement.placement.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.placement.placement.Admin;
import com.placement.placement.service.AdminService;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // Admin Registration
    @PostMapping("/register")
    public ResponseEntity<?> registerAdmin(
            @RequestBody Admin admin) {

        try {
            Admin savedAdmin =
                    adminService.registerAdmin(admin);

            return ResponseEntity.ok(savedAdmin);

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    // Admin Login
    @PostMapping("/login")
    public ResponseEntity<?> loginAdmin(
            @RequestBody Admin admin) {

        try {
            Admin loggedInAdmin =
                    adminService.loginAdmin(
                            admin.getEmail(),
                            admin.getPassword()
                    );

            return ResponseEntity.ok(loggedInAdmin);

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
}
