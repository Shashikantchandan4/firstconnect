package com.firstconnect.ems.service;

import com.firstconnect.ems.domain.InviteStatus;
import com.firstconnect.ems.model.Invite;
import com.firstconnect.ems.model.Person;
import com.firstconnect.ems.repo.InviteRepository;
import com.firstconnect.ems.repo.PersonRepository;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminService {
    private final PersonRepository personRepository;
    private final InviteRepository inviteRepository;

    public AdminService(PersonRepository personRepository, InviteRepository inviteRepository) {
        this.personRepository = personRepository;
        this.inviteRepository = inviteRepository;
    }

    @Transactional
    public Person validateAndIssueCode(String tempCode) {
        Person p = personRepository.findByTempCode(tempCode)
                .orElseThrow(() -> new IllegalArgumentException("Onboarding not submitted for tempCode: " + tempCode));
        if (p.getCode() == null) {
            String prefix = p.getType().name().substring(0, 1) + "-";
            p.setCode(prefix + RandomStringUtils.randomAlphanumeric(6).toUpperCase());
        }
        Invite invite = inviteRepository.findByTempCode(tempCode)
                .orElseThrow(() -> new IllegalArgumentException("Invite missing"));
        invite.setStatus(InviteStatus.VALIDATED);
        return personRepository.save(p);
    }
}
