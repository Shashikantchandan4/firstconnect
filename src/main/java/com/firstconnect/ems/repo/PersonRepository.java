package com.firstconnect.ems.repo;

import com.firstconnect.ems.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PersonRepository extends JpaRepository<Person, Long> {
    Optional<Person> findByTempCode(String tempCode);
}
