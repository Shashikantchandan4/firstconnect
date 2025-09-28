package com.firstconnect.ems.controller;

import com.firstconnect.ems.model.Person;
import com.firstconnect.ems.repo.PersonRepository;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class ExportController {
    private final PersonRepository personRepository;
    public ExportController(PersonRepository personRepository){ this.personRepository = personRepository; }

    @GetMapping("/export")
    public void exportCsv(HttpServletResponse response) throws IOException {
        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=master_export.csv");
        List<Person> list = personRepository.findAll();
        try (PrintWriter w = response.getWriter()) {
            w.println("code,type,name,email,mobile,employmentCity,employmentState,projectCode,docsStatus");
            for (Person p : list) {
                String status = (p.getAadharFrontPath()!=null && p.getAadharBackPath()!=null && p.getPhotoPath()!=null) ? "BASIC_OK" : "MISSING";
                w.printf("%s,%s,%s,%s,%s,%s,%s,%s,%s%n",
                        p.getCode(), p.getType(), safe(p.getName()), p.getEmail(), p.getMobile(),
                        p.getEmploymentCity(), p.getEmploymentState(),
                        p.getProject()!=null? p.getProject().getCode(): "",
                        status);
            }
        }
    }
    private String safe(String s){ return s==null? "" : s.replaceAll(",", " "); }
}
