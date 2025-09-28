package com.firstconnect.ems.controller;

import com.firstconnect.ems.dto.OtpConfirm;
import com.firstconnect.ems.dto.OtpRequest;
import com.firstconnect.ems.service.OtpService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/verify")
public class VerificationController {
    private final OtpService otpService;
    public VerificationController(OtpService otpService){ this.otpService = otpService; }

    @PostMapping("/request")
    public ResponseEntity<Map<String,String>> request(@Valid @RequestBody OtpRequest req){
        String otp = otpService.createOtp(req.getIdentifier(), req.getChannel());
        // For demo we return OTP in response. In production, remove this.
        return ResponseEntity.ok(Map.of("sent","true","otp", otp));
    }

    @PostMapping("/confirm")
    public ResponseEntity<Map<String,Boolean>> confirm(@Valid @RequestBody OtpConfirm req){
        boolean ok = otpService.verifyOtp(req.getIdentifier(), req.getChannel(), req.getOtp());
        return ResponseEntity.ok(Map.of("verified", ok));
    }
}
