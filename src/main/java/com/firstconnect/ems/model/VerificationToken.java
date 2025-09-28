package com.firstconnect.ems.model;

import com.firstconnect.ems.domain.VerificationChannel;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@Table(indexes = {@Index(columnList = "identifier,channel")})
public class VerificationToken {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String identifier; // email or mobile
    @Enumerated(EnumType.STRING)
    private VerificationChannel channel;
    private String otp;
    private Instant expiresAt;
    private boolean used;
}
