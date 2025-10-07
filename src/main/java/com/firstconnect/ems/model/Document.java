package com.firstconnect.ems.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Document {
    @Id
    @GeneratedValue
    private Long id;

    private String type;     // e.g. "AADHAAR", "PAN", "RESUME"
    private String fileName; // stored name
    private String filePath; // server path
    private String contentType;

    @ManyToOne
    private Person person;
}
