package com.firstconnect.ems.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.firstconnect.ems.model.Document;
import com.firstconnect.ems.model.Person;

import java.util.List;

public interface DocumentRepository extends JpaRepository<Document, Long> {

    // Fetch all docs belonging to a person
    List<Document> findByPerson(Person person);

    // Optional: fetch by fileName (useful for serving files)
    Document findByFileName(String fileName);
}
