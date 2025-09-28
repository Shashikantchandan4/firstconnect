package com.firstconnect.ems.service;

import com.firstconnect.ems.domain.VerificationChannel;
import com.firstconnect.ems.model.VerificationToken;
import com.firstconnect.ems.repo.VerificationTokenRepository;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
public class OtpService {
    private final VerificationTokenRepository repo;

    public OtpService(VerificationTokenRepository repo) {
        this.repo = repo;
    }

    public String createOtp(String identifier, VerificationChannel channel) {
        String otp = RandomStringUtils.randomNumeric(6);
        VerificationToken token = VerificationToken.builder()
                .identifier(identifier)
                .channel(channel)
                .otp(otp)
                .expiresAt(Instant.now().plus(10, ChronoUnit.MINUTES))
                .used(false)
                .build();
        repo.save(token);
        // In production: send via Email/SMS provider.
        return otp;
    }

    public boolean verifyOtp(String identifier, VerificationChannel channel, String otp) {
        return repo.findTopByIdentifierAndChannelAndUsedIsFalseOrderByIdDesc(identifier, channel)
                .filter(t -> t.getExpiresAt().isAfter(Instant.now()))
                .filter(t -> t.getOtp().equals(otp))
                .map(t -> { t.setUsed(true); repo.save(t); return true; })
                .orElse(false);
    }
}
