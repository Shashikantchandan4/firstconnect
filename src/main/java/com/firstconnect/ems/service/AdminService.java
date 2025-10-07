package com.firstconnect.ems.service;

import com.firstconnect.ems.domain.InviteStatus;
import com.firstconnect.ems.model.Invite;
import com.firstconnect.ems.model.Person;
import com.firstconnect.ems.repo.InviteRepository;
import com.firstconnect.ems.repo.PersonRepository;

import java.util.List;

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

    /** Step 1: HR/Compliance marks record as UNDER_VERIFICATION */
    @Transactional
    public Invite sendForVerification(String tempCode) {
        Invite invite = inviteRepository.findByTempCode(tempCode)
                .orElseThrow(() -> new IllegalArgumentException("Invite not found"));
        invite.setStatus(InviteStatus.UNDER_VERIFICATION);
        return inviteRepository.save(invite);
    }

    /** Step 2: After BGV passes, Admin validates and issues employee code */
    @Transactional
    public Person validateAndOnboard(String tempCode) {
        Person p = personRepository.findByTempCode(tempCode)
                .orElseThrow(() -> new IllegalArgumentException("Form not submitted for tempCode: " + tempCode));

        if (p.getCode() == null) {
            String prefix = p.getType().name().substring(0, 1) + "-";
            p.setCode(prefix + RandomStringUtils.randomAlphanumeric(6).toUpperCase());
        }

        Invite invite = inviteRepository.findByTempCode(tempCode)
                .orElseThrow(() -> new IllegalArgumentException("Invite missing"));
        invite.setStatus(InviteStatus.ONBOARDED);
        inviteRepository.save(invite);

        return personRepository.save(p);
    }

    /** Optional: Reject candidate */
    @Transactional
    public Invite reject(String tempCode) {
        Invite invite = inviteRepository.findByTempCode(tempCode)
                .orElseThrow(() -> new IllegalArgumentException("Invite not found"));
        invite.setStatus(InviteStatus.REJECTED);
        return inviteRepository.save(invite);
    }
    @Transactional
    public List<Invite> listInvites() {
        return inviteRepository.findAll();
    }  
    

}
