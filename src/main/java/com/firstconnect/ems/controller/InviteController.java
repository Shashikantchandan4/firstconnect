package com.firstconnect.ems.controller;

import com.firstconnect.ems.dto.InviteRequest;
import com.firstconnect.ems.model.Invite;
import com.firstconnect.ems.service.InviteService;
import com.firstconnect.ems.service.NotificationService;
import com.firstconnect.ems.domain.PersonType;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.apache.commons.csv.*;

import java.io.*;
import java.util.*;

@RestController
@RequestMapping("/api/invites")
public class InviteController {
    private final InviteService service;
    private final NotificationService notificationService;

    public InviteController(InviteService service, NotificationService notificationService){
        this.service = service;
        this.notificationService = notificationService;
    }

    @PostMapping
    public ResponseEntity<Invite> create(@Valid @RequestBody InviteRequest req){
        Invite invite = service.createInvite(req);
        notificationService.sendInvite(invite);
        return ResponseEntity.ok(invite);
    }

    @PostMapping("/bulk")
    public ResponseEntity<List<Invite>> bulkUpload(@RequestParam("file") MultipartFile file) throws Exception {
        List<Invite> invites = new ArrayList<>();
        try (Reader reader = new InputStreamReader(file.getInputStream())) {
            Iterable<CSVRecord> records = CSVFormat.DEFAULT
                .withHeader("type","name","mobile","email","employmentCity","employmentState","designation","projectCode")
                .withFirstRecordAsHeader()
                .parse(reader);
            for (CSVRecord record : records) {
                InviteRequest req = new InviteRequest();
                req.setType(PersonType.valueOf(record.get("type")));
                req.setName(record.get("name"));
                req.setMobile(record.get("mobile"));
                req.setEmail(record.get("email"));
                req.setEmploymentCity(record.get("employmentCity"));
                req.setEmploymentState(record.get("employmentState"));
                req.setDesignation(record.get("designation"));
                req.setProjectCode(record.get("projectCode"));
                Invite invite = service.createInvite(req);
                invites.add(invite);
                //notificationService.sendInvite(invite);
            }
        }
        return ResponseEntity.ok(invites);
    }
    @PostMapping("/sendSelected")
    public ResponseEntity<List<Invite>> sendSelected(@RequestParam List<Long> ids) {
        List<Invite> invites = service.findAllById(ids);
        invites.forEach(notificationService::sendInvite);
        return ResponseEntity.ok(invites);
    }
}
