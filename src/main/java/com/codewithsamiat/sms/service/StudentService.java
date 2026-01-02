package com.codewithsamiat.sms.service;

import com.codewithsamiat.sms.dto.StudentRequestDTO;
import com.codewithsamiat.sms.model.Student;

import java.util.List;
import java.util.UUID;

public interface StudentService {

    Student createStudent(Student student);
    List<Student> getAllStudents();
    Student getStudentById(UUID id);
    Student updateStudent(UUID id, StudentRequestDTO dto);
    void deleteStudent(UUID id);
}
