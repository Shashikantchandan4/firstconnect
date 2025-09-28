package com.firstconnect.ems.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
public class ProjectDto {
    @NotBlank
    private String code;

    @NotBlank
    private String name;

    private String description;
}
