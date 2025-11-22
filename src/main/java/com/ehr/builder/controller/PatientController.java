package com.ehr.builder.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ehr.builder.dto.PatientRequest;
import com.ehr.builder.model.Patient;
import com.ehr.builder.service.PatientService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/patients")
public class PatientController {
    
    private final PatientService service;

    public PatientController(PatientService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public Patient register(@RequestBody PatientRequest request) {
        Patient newPatient = service.registerPatient(request);
        System.out.println(newPatient);

        return newPatient;
    }
    
}
