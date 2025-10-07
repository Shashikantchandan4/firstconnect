package com.firstconnect.ems.service;

import com.firstconnect.ems.domain.InviteStatus;
import com.firstconnect.ems.dto.OnboardingForm;
import com.firstconnect.ems.model.Invite;
import com.firstconnect.ems.model.Person;
import com.firstconnect.ems.repo.InviteRepository;
import com.firstconnect.ems.repo.PersonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
public class OnboardingService {
    private final InviteRepository inviteRepository;
    private final PersonRepository personRepository;
    private final StorageService storageService;

    public OnboardingService(InviteRepository inviteRepository,
                             PersonRepository personRepository,
                             StorageService storageService) {
        this.inviteRepository = inviteRepository;
        this.personRepository = personRepository;
        this.storageService = storageService;
    }

    @Transactional
    public Person submit(String tempCode, OnboardingForm form,
                         MultipartFile aadharFront, MultipartFile aadharBack, MultipartFile photo,
                         MultipartFile cancelledCheque, MultipartFile educationCert, MultipartFile panCard,
                         MultipartFile drivingLicense) throws Exception {
        Invite invite = inviteRepository.findByTempCode(tempCode)
                .orElseThrow(() -> new IllegalArgumentException("Invalid temp code"));

        Person p = personRepository.findByTempCode(tempCode).orElse(Person.builder().build());
        p.setTempCode(tempCode);
        p.setType(invite.getType());
        p.setProject(invite.getProject());

        p.setName(form.getName());
        p.setEmail(form.getEmail());
        p.setMobile(form.getMobile());
        p.setDateOfBirth(form.getDateOfBirth());
        p.setAddress(form.getAddress());
        p.setEmploymentCity(form.getEmploymentCity());
        p.setEmploymentState(form.getEmploymentState());

        p.setAadharNumber(form.getAadharNumber());
        p.setPanNumber(form.getPanNumber());
        p.setBankAccountNumber(form.getBankAccountNumber());
        p.setIfsc(form.getIfsc());
        p.setBankName(form.getBankName());
        p.setFathersName(form.getFathersName());
        p.setHighestQualification(form.getHighestQualification());
        p.setDrivingLicenseNumber(form.getDrivingLicenseNumber());
        
        p.setAadharFrontPath(storageService.storeFile(aadharFront));
        p.setAadharBackPath(storageService.storeFile(aadharBack));
        p.setPhotoPath(storageService.storeFile(photo));
        p.setCancelledChequePath(storageService.storeFile(cancelledCheque));
        p.setEducationCertPath(storageService.storeFile(educationCert));
        p.setPanCardPath(storageService.storeFile(panCard));
        p.setDrivingLicensePath(storageService.storeFile(drivingLicense));

        //invite.setStatus(InviteStatus.COMPLETED);
        return personRepository.save(p);
    }
}
