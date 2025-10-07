package com.firstconnect.ems.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.firstconnect.ems.service.ProjectService;

@Controller
@RequestMapping("/admin")
public class ProjectPageController {

    private final ProjectService service;

    public ProjectPageController(ProjectService service) {
        this.service = service;
    }

    @GetMapping("/project-options")
    public String projectOptions(Model model) {
        model.addAttribute("projects", service.getAll());
        return "fragments/project-options :: options";
    }
}
