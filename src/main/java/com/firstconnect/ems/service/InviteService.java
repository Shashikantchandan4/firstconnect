package com.firstconnect.ems.service;

import com.firstconnect.ems.domain.InviteStatus;
import com.firstconnect.ems.dto.InviteRequest;
import com.firstconnect.ems.model.Invite;
import com.firstconnect.ems.model.Project;
import com.firstconnect.ems.repo.InviteRepository;
import com.firstconnect.ems.repo.ProjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
public class InviteService {
    private final ProjectRepository projectRepository;
    private final InviteRepository inviteRepository;
    private final TempCodeGenerator codeGenerator;

    public InviteService(ProjectRepository projectRepository,
                         InviteRepository inviteRepository,
                         TempCodeGenerator codeGenerator) {
        this.projectRepository = projectRepository;
        this.inviteRepository = inviteRepository;
        this.codeGenerator = codeGenerator;
    }

    @Transactional
    public Invite createInvite(InviteRequest req) {
        Project project = projectRepository.findByCode(req.getProjectCode())
                .orElseThrow(() -> new IllegalArgumentException("Project not found: " + req.getProjectCode()));

        Invite invite = Invite.builder()
                .type(req.getType())
                .name(req.getName())
                .mobile(req.getMobile())
                .email(req.getEmail())
                .employmentCity(req.getEmploymentCity())
                .employmentState(req.getEmploymentState())
                .designation(req.getDesignation())
                .project(project)
                .tempCode(codeGenerator.generate())
                .status(InviteStatus.SENT)
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();

        return inviteRepository.save(invite);
    }
}
