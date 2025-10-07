package com.firstconnect.ems.controller;

import com.firstconnect.ems.dto.ProjectDto;
import com.firstconnect.ems.model.Project;
import com.firstconnect.ems.service.ProjectService;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService service;

    public ProjectController(ProjectService service) {
        this.service = service;
    }

    @GetMapping
    public List<Project> list() {
        return service.getAll();
    }

    @PostMapping
    public ResponseEntity<Project> create(@Valid @RequestBody ProjectDto dto) {
        return ResponseEntity.ok(service.create(dto));
    }
}
