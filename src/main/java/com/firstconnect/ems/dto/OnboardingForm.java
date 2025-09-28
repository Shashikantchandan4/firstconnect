package com.firstconnect.ems.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
public class OnboardingForm {

    // Basic details
    @NotBlank
    private String name;

    @Email
    private String email;

    @Pattern(regexp = "^\\d{10}$")
    private String mobile;

    @NotNull
    private LocalDate dateOfBirth;

    @NotBlank
    private String address;

    @NotBlank
    private String employmentCity;

    @NotBlank
    private String employmentState;

    // KYC details
    @NotBlank
    private String aadharNumber;

    private String panNumber;
    private String bankAccountNumber;
    private String ifsc;
    private String bankName;
    private String fathersName;
    private String highestQualification;
    private String drivingLicenseNumber;
}
