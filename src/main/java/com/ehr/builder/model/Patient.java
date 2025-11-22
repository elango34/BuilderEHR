package com.ehr.builder.model;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

// only this will be enough and it will internally create the builder for each field and finally returns this object.
@Builder
@Getter
@ToString
public class Patient {
    private int id;
    private String firstName;
    private String lastName;
    private String sex;
    private long mobile;
    private String status;
}
