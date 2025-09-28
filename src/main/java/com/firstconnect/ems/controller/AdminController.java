package com.firstconnect.ems.controller;

import com.firstconnect.ems.model.Person;
import com.firstconnect.ems.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final AdminService adminService;
    public AdminController(AdminService adminService){ this.adminService = adminService; }

    @PostMapping("/validate/{tempCode}")
    public ResponseEntity<Person> validate(@PathVariable String tempCode){
        return ResponseEntity.ok(adminService.validateAndIssueCode(tempCode));
    }
}
