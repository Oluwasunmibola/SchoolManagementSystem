package com.codewithsamiat.sms.controller;

import com.codewithsamiat.sms.dto.StudentRequestDTO;
import com.codewithsamiat.sms.dto.StudentResponseDTO;
import com.codewithsamiat.sms.mapper.StudentMapper;
import com.codewithsamiat.sms.model.Student;
import com.codewithsamiat.sms.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/students")
@Tag(name = "Student", description = "APIs for student in management system.")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping(value="/createStudent", consumes = {
            MediaType.APPLICATION_JSON_VALUE}, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Create a new student.", description = "This API creates a new student.")
    public StudentResponseDTO createStudent(@RequestBody StudentRequestDTO dto){
        Student student = StudentMapper.studentDTOToStudent(dto);
        Student savedStudent = studentService.createStudent(student);
        return StudentMapper.studentToStudentDTO(savedStudent);
    }

    @GetMapping(value="/getAllStudents", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Get all students.", description = "This API gets all students from the database.")
    public List<StudentResponseDTO> getAllStudents(){
        return studentService.getAllStudents().stream().map(StudentMapper::studentToStudentDTO).toList();
    }

    @GetMapping(value="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Get student by ID.", description = "This API gets student by ID.")
    public StudentResponseDTO getStudentById(@PathVariable UUID id){
        Student student = studentService.getStudentById(id);
        return StudentMapper.studentToStudentDTO(student);
    }

    @PutMapping(value="/updateStudent/{id}", consumes = {
            MediaType.APPLICATION_JSON_VALUE}, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Update student by ID.", description = "This API updates student by ID.")
    public StudentResponseDTO updateStudent(@PathVariable UUID id, @RequestBody StudentRequestDTO dto){
        Student updated = studentService.updateStudent(id, dto);
        return StudentMapper.studentToStudentDTO(updated);
    }

    @DeleteMapping(value = "/deleteStudent/{id}", consumes = {
            MediaType.APPLICATION_JSON_VALUE}, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Delete student by ID.", description = "This API deletes student by ID.")
    public void deleteStudent(@PathVariable UUID id){
        studentService.deleteStudent(id);
    }
}
