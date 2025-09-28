package com.firstconnect.ems.model;

import com.firstconnect.ems.domain.InviteStatus;
import com.firstconnect.ems.domain.PersonType;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@Table(indexes = {@Index(columnList = "tempCode", unique = true)})
public class Invite {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private PersonType type;

    private String name;
    private String mobile;
    private String email;
    private String employmentCity;
    private String employmentState;
    private String designation;

    @ManyToOne(optional = false)
    private Project project;

    @Column(nullable = false, unique = true)
    private String tempCode;

    @Enumerated(EnumType.STRING)
    private InviteStatus status;

    private Instant createdAt;
    private Instant updatedAt;
}
