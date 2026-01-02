package com.codewithsamiat.sms.dto;

import lombok.Data;

@Data
public class StudentRequestDTO {

    private String firstName;
    private String lastName;
    private String email;
    private String course;
    private int age;
}
