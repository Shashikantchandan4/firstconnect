package com.firstconnect.ems.controller;

import com.firstconnect.ems.dto.ProjectDto;
import com.firstconnect.ems.model.Project;
import com.firstconnect.ems.repo.ProjectRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    private final ProjectRepository repo;
    public ProjectController(ProjectRepository repo){ this.repo = repo; }

    @PostMapping
    public ResponseEntity<Project> create(@Valid @RequestBody ProjectDto dto){
        Project p = Project.builder().code(dto.getCode()).name(dto.getName()).description(dto.getDescription()).build();
        return ResponseEntity.ok(repo.save(p));
    }
}
