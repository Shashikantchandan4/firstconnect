package com.firstconnect.ems.dto;

import com.firstconnect.ems.domain.PersonType;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter
public class InviteRequest {
    @NotNull private PersonType type;
    @NotBlank private String name;
    @Pattern(regexp = "^\\d{10}$") private String mobile;
    @Email private String email;
    @NotBlank private String employmentCity;
    @NotBlank private String employmentState;
    private String designation;
    @NotBlank private String projectCode;
}
