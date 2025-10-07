package com.firstconnect.ems.model;

import com.firstconnect.ems.domain.PersonType;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Person {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private PersonType type;

    @Column(unique = true)
    private String code; // final employee/vendor code

    private String name;
    private String email;
    private String mobile;
    private LocalDate dateOfBirth;
    private String address;
    private String employmentCity;
    private String employmentState;

    private String aadharNumber;
    private String panNumber;
    private String bankAccountNumber;
    private String ifsc;
    private String bankName;
    private String fathersName;
    private String highestQualification;
    private String drivingLicenseNumber;

    // file paths
    private String aadharFrontPath;
    private String aadharBackPath;
    private String photoPath;
    private String cancelledChequePath;
    private String educationCertPath;
    private String panCardPath;
    private String drivingLicensePath;

    @ManyToOne
    private Project project;

    @Column(unique = true)
    private String tempCode;
    
    @Column(nullable = false)
    private String status; // FORM_SUBMITTED, VERIFIED, ONBOARDED
    @OneToMany(mappedBy = "person", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Document> documents = new ArrayList<>();

}
