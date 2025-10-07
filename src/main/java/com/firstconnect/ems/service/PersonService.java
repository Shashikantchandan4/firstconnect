package com.firstconnect.ems.service;

import com.firstconnect.ems.model.Person;
import com.firstconnect.ems.repo.PersonRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonService {

    private final PersonRepository personRepository;

    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public List<Person> getAllPersons() {
        return personRepository.findAll();
    }

    public List<Person> getPersonsByStatus(String status) {
        return personRepository.findByStatus(status);
    }

    public Optional<Person> getByTempCode(String tempCode) {
        return personRepository.findByTempCode(tempCode);
    }
}
