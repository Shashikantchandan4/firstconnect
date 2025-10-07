package com.firstconnect.ems.controller;

import com.firstconnect.ems.dto.OnboardingForm;
import com.firstconnect.ems.model.Person;
import com.firstconnect.ems.service.EmployeeFormService;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/forms")
public class EmployeeFormController {

    private final EmployeeFormService service;

    public EmployeeFormController(EmployeeFormService service) {
        this.service = service;
    }

    /**
     * ✅ Endpoint 1: Multipart (for real-world with file uploads)
     */
    /*@PostMapping(value = "/{tempCode}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Person> submitFormMultipart(
            @PathVariable String tempCode,
            @Valid @RequestPart("form") OnboardingForm form,
            @RequestPart(value = "aadharFront", required = false) MultipartFile aadharFront,
            @RequestPart(value = "aadharBack", required = false) MultipartFile aadharBack,
            @RequestPart(value = "photo", required = false) MultipartFile photo,
            @RequestPart(value = "cancelledCheque", required = false) MultipartFile cancelledCheque,
            @RequestPart(value = "educationCert", required = false) MultipartFile educationCert,
            @RequestPart(value = "panCard", required = false) MultipartFile panCard,
            @RequestPart(value = "drivingLicense", required = false) MultipartFile drivingLicense
    ) throws Exception {
        return ResponseEntity.ok(
                service.submitForm(tempCode, form, aadharFront, aadharBack, photo,
                        cancelledCheque, educationCert, panCard, drivingLicense)
        );
    }*/
    
    @PostMapping(value = "/api/forms/{tempCode}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> submitEmployeeForm(
            @PathVariable String tempCode,
            @RequestPart("form") OnboardingForm form,
            @RequestPart("files") List<MultipartFile> files) {

        service.saveEmployeeForm(tempCode, form, files);
        return ResponseEntity.ok("Form submitted successfully!");
    }


    /**
     * ✅ Endpoint 2: JSON only (easy testing, no file uploads)
     */
	/*
	 * @PostMapping(value = "/json/{tempCode}", consumes =
	 * MediaType.APPLICATION_JSON_VALUE) public ResponseEntity<Person>
	 * submitFormJson(
	 * 
	 * @PathVariable String tempCode,
	 * 
	 * @Valid @RequestBody OnboardingForm form ) throws Exception { return
	 * ResponseEntity.ok( service.submitForm(tempCode, form, null, null, null, null,
	 * null, null, null) ); }
	 */
}
