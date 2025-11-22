package com.ehr.builder.repo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.ehr.builder.model.Patient;

@Repository
public class PatientRepo {
    // store it in list instead of db 
    // what type of list?
    // Patient object from model

    private final List<Patient> patients = new ArrayList<>();

    public Patient save(Patient patient) {
        System.out.println("💾 [DB] Saving patient: " + patient);
        System.out.println(patients);
        patients.add(patient);
        return patient;
    }   

}
