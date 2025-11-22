package com.ehr.builder.service;

import org.springframework.stereotype.Service;

import com.ehr.builder.dto.PatientRequest;
import com.ehr.builder.model.Patient;
import com.ehr.builder.repo.PatientRepo;

@Service
public class PatientService {
    
    // This is where it receives the request object, process it and validate, build the actual object
    // save it in db

    // set the repo, autowire will do the injection automatically
    private final PatientRepo repo;

    public PatientService(PatientRepo repo) {
        this.repo = repo;
    }

    public Patient registerPatient(PatientRequest request) {

        // skipping the validation from the request body

        // call the patient builder from model and pass the value you got from request
        // Instead of calling the patient constructor you are calling the builder and it will give you the final object with those values instantiated in the object.
        Patient newPatient = Patient.builder()
                            .id(0)
                            .firstName(request.getFirstName())
                            .lastName(request.getLastName())
                            .mobile(request.getMobile())
                            .sex(request.getSex())
                            .status(request.getStatus())
                            .build();
        
        // pass the newPatient object to repo and it will be saved there
        
        return repo.save(newPatient);
                            
    }




}
