package com.ehr.builder.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PatientRequest {
    // what's the use of DTO request ?
    // First hit after controller so this will hide few things
    // give the setter and getter so the request body will be converted to each field.
    // Internally it uses the spring boot jackson lib to convert the json to fields in request field
    // Finally this can be used in service

    private String firstName;
    private String lastName;
    private String email;
    private String sex;
    private long mobile;
    private String status;

}
