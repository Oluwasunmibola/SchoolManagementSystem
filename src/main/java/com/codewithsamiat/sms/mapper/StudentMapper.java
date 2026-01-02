package com.codewithsamiat.sms.mapper;

import com.codewithsamiat.sms.dto.StudentRequestDTO;
import com.codewithsamiat.sms.dto.StudentResponseDTO;
import com.codewithsamiat.sms.model.Student;

public class StudentMapper {

    public static Student studentDTOToStudent(StudentRequestDTO dto){
        Student student = new Student();
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());
        student.setCourse(dto.getCourse());
        student.setAge(dto.getAge());
        return student;
    }

    public static StudentResponseDTO studentToStudentDTO(Student student){
        StudentResponseDTO dto = new StudentResponseDTO();
        dto.setStudentId(student.getStudentId());
        dto.setFullName(student.getFirstName() + " " + student.getLastName());
        dto.setEmail(student.getEmail());
        dto.setCourse(student.getCourse());
        dto.setAge(student.getAge());
        return dto;
    }
}
