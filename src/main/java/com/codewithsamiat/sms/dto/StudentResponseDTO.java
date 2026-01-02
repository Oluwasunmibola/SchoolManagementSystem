package com.codewithsamiat.sms.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class StudentResponseDTO {

    private UUID studentId;
    private String fullName;
    private String email;
    private String course;
    private int age;
}
