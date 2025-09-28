package com.firstconnect.ems.controller;

import com.firstconnect.ems.dto.OnboardingForm;
import com.firstconnect.ems.model.Person;
import com.firstconnect.ems.service.OnboardingService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/onboarding")
public class OnboardingController {
    private final OnboardingService service;
    public OnboardingController(OnboardingService service){ this.service = service; }

    @PostMapping("/{tempCode}")
    public ResponseEntity<Person> submit(@PathVariable String tempCode,
                                         @Valid @RequestBody OnboardingForm form,
                                         @RequestPart(value="aadharFront", required=false) MultipartFile aadharFront,
                                         @RequestPart(value="aadharBack", required=false) MultipartFile aadharBack,
                                         @RequestPart(value="photo", required=false) MultipartFile photo,
                                         @RequestPart(value="cancelledCheque", required=false) MultipartFile cancelledCheque,
                                         @RequestPart(value="educationCert", required=false) MultipartFile educationCert,
                                         @RequestPart(value="panCard", required=false) MultipartFile panCard,
                                         @RequestPart(value="drivingLicense", required=false) MultipartFile drivingLicense
                                         ) throws Exception {
        return ResponseEntity.ok(
            service.submit(tempCode, form, aadharFront, aadharBack, photo, cancelledCheque, educationCert, panCard, drivingLicense)
        );
    }
}
