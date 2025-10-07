package com.firstconnect.ems.web;

import com.firstconnect.ems.service.PersonService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/admin")
public class PersonPageController {

    private final PersonService personService;

    public PersonPageController(PersonService personService) {
        this.personService = personService;
    }

    // Load all persons
    @GetMapping("/persons")
    public String listPersons(Model model) {
        model.addAttribute("persons", personService.getAllPersons());
        return "fragments/person-rows :: rows";
    }

    // Load persons by status (e.g. PENDING, SENT, FORM_SUBMITTED)
    @GetMapping("/persons/status/{status}")
    public String listByStatus(@PathVariable String status, Model model) {
        model.addAttribute("persons", personService.getPersonsByStatus(status));
        return "fragments/person-rows :: rows";
    }

    // Load a single person details by tempCode
    @GetMapping("/person/{tempCode}")
    public String personDetails(@PathVariable String tempCode, Model model) {
        return personService.getByTempCode(tempCode)
                .map(person -> {
                    model.addAttribute("person", person);
                    return "fragments/person-details :: details";
                })
                .orElse("fragments/person-details :: notfound");
    }
}
