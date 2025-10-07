package com.firstconnect.ems.service;

import com.firstconnect.ems.domain.InviteStatus;
import com.firstconnect.ems.dto.OnboardingForm;
import com.firstconnect.ems.model.Document;
import com.firstconnect.ems.model.Invite;
import com.firstconnect.ems.model.Person;
import com.firstconnect.ems.repo.DocumentRepository;
import com.firstconnect.ems.repo.InviteRepository;
import com.firstconnect.ems.repo.PersonRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

@Service
public class EmployeeFormService {

    private final PersonRepository personRepository;
    private final InviteRepository inviteRepository;
    private final DocumentRepository documentRepository;
    private final StorageService fileStorageService;

    public EmployeeFormService(PersonRepository personRepository,
                         InviteRepository inviteRepository,
                         DocumentRepository documentRepository,
                         StorageService fileStorageService) {
        this.personRepository = personRepository;
        this.inviteRepository = inviteRepository;
        this.documentRepository = documentRepository;
        this.fileStorageService = fileStorageService;
    }

    @Transactional
    public void saveEmployeeForm(String tempCode, OnboardingForm form, List<MultipartFile> files) {
        Invite invite = inviteRepository.findByTempCode(tempCode)
                .orElseThrow(() -> new IllegalArgumentException("Invalid tempCode"));

        Person person = new Person();
        person.setName(form.getName());
        person.setEmail(form.getEmail());
        person.setMobile(form.getMobile());
        //person.setCity(form.getAddress());
        person.setProject(invite.getProject());
        person.setStatus("FORM_SUBMITTED");
        person.setTempCode(tempCode);

        Person savedPerson = personRepository.save(person);

        // Save documents
        for (MultipartFile file : files) {
            if (!file.isEmpty()) {
                try {
                    String fileName = fileStorageService.storeFile(file);

                    Document doc = new Document();
                    doc.setType("UPLOAD"); // you can map real type if the form includes document type
                    doc.setFileName(fileName);
                    doc.setFilePath("/uploads/" + fileName);
                    doc.setContentType(file.getContentType());
                    doc.setPerson(savedPerson);

                    documentRepository.save(doc);
                } catch (IOException e) {
                    throw new RuntimeException("Error saving file: " + file.getOriginalFilename(), e);
                }
            }
        }
    }
}