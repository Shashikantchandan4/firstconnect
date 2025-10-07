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
import java.util.List;
import java.util.Optional;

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
                .status(InviteStatus.PENDING)
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();

        return inviteRepository.save(invite);
    }
    @Transactional
    public List<Invite> listInvites() {
        return inviteRepository.findAll();
    }
    
    public List<Invite> findAllById(List<Long> ids) {
        List<Invite> invites = inviteRepository.findAllById(ids);        
        return invites;
    }
    public List<Invite> getInvitesByStatus(String status) {
        InviteStatus enumStatus = InviteStatus.valueOf(status.toUpperCase()); // convert string → enum
        return inviteRepository.findByStatus(enumStatus);
    }
    public Optional<Invite> getByTempCode(String tempCode) {
        return inviteRepository.findByTempCode(tempCode);
    }
    public Invite save(Invite invite) {
        return inviteRepository.save(invite);
    }

}
