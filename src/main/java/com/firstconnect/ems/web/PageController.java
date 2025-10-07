package com.firstconnect.ems.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.firstconnect.ems.service.InviteService;

@Controller
public class PageController {
	
	private final InviteService invitePageService;

    public PageController(InviteService invitePageService) {
        this.invitePageService = invitePageService;
    }

    @GetMapping("/")
    public String home() {
        return "index";  // maps to templates/index.html
    }

    @GetMapping("/invites")
    public String invites() {
        return "invites";  // templates/invites.html
    }

    @GetMapping("/review")
    public String review() {
        return "review";   // templates/review.html
    }
    
	/*
	 * @GetMapping("/api/admin/invites") public String getInvites(Model model) {
	 * model.addAttribute("invites", invitePageService.listInvites()); return
	 * "fragments/invite-rows :: rows"; // Thymeleaf fragment }
	 */
    
    @GetMapping("/projects")
    public String projectsPage() {
        return "projects";
    }
    
}
