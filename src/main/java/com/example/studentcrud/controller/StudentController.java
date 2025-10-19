package com.example.studentcrud.controller;

import com.example.studentcrud.dto.StudentRequest;
import com.example.studentcrud.entity.Student;
import com.example.studentcrud.service.StudentService;
import jakarta.validation.Valid;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    StudentService studentService;
    private static final Logger logger = LoggerFactory.getLogger(StudentController.class);

    @GetMapping
    public List<Student> getAllStudents() {
        logger.info("Get all students");
        return studentService.getAllStudents();

    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        logger.info("Get student by id: " + id);
        return studentService.getStudentById(id);
    }

    @PostMapping
    public ResponseEntity<Student> addStudent(@Valid @RequestBody StudentRequest studentRequest) {
        logger.info("Add student: " + studentRequest.getName());
        Student student = new Student();
        student.setName(studentRequest.getName());
        student.setEmail(studentRequest.getEmail());
        Student saved = studentService.createStudent(student);

        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable long id, @RequestBody Student student) {
        logger.info("Update student by id: " + id);
        return studentService.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public void deleteStudentById(@PathVariable Long id) {
        logger.info("Delete student by id: " + id);

        studentService.deleteStudentById(id);
    }

    @DeleteMapping
    public void deleteAllStudents() {
        logger.info("Delete all students");
        studentService.deleteAllStudents();
    }


}
