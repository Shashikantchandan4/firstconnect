package com.firstconnect.ems.controller;

import com.firstconnect.ems.model.Invite;
import com.firstconnect.ems.model.Person;
import com.firstconnect.ems.service.AdminService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;
    public AdminController(AdminService adminService) { this.adminService = adminService; }
	

    @PostMapping("/sendForVerification")
    public ResponseEntity<Invite> sendForVerification(@RequestParam String tempCode) {
        return ResponseEntity.ok(adminService.sendForVerification(tempCode));
    }

    @PostMapping("/validate")
    public ResponseEntity<Person> validateAndOnboard(@RequestParam String tempCode) {
        return ResponseEntity.ok(adminService.validateAndOnboard(tempCode));
    }

    @PostMapping("/reject")
    public ResponseEntity<Invite> reject(@RequestParam String tempCode) {
        return ResponseEntity.ok(adminService.reject(tempCode));
    } 
	/*
	 * @GetMapping("/invites") public String getInvites(Model model) {
	 * model.addAttribute("invites", adminService.listInvites()); return
	 * "fragments/invite-rows :: rows"; }
	 */



    
}
