package com.firstconnect.ems.service;

import com.firstconnect.ems.dto.ProjectDto;
import com.firstconnect.ems.model.Project;
import com.firstconnect.ems.repo.ProjectRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {
    private final ProjectRepository repo;
    public ProjectService(ProjectRepository repo) { this.repo = repo; }

    public List<Project> getAll() { return repo.findAll(); }

    public Project create(ProjectDto dto) {
        Project p = Project.builder()
                .code(dto.getCode())
                .name(dto.getName())
                .description(dto.getDescription())
                .build();
        return repo.save(p);
    }
}
