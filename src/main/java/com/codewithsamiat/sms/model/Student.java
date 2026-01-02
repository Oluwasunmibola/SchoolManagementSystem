package com.codewithsamiat.sms.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue
    @Column(nullable = false, updatable = false)
    private UUID studentId;
    private String firstName;
    private String lastName;
    private String email;
    private String course;
    private int age;
}
