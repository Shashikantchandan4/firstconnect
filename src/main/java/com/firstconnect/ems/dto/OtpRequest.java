package com.firstconnect.ems.dto;

import com.firstconnect.ems.domain.VerificationChannel;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
public class OtpRequest {
    @NotBlank
    private String identifier;   // email or mobile

    @NotNull
    private VerificationChannel channel;
}
