package com.college.student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    StudentService service;

    @PostMapping("/save")
    public ResponseEntity<Student> addStudent(@RequestBody Student student){
        Student student1 = service.saveStudent(student);
        return new ResponseEntity<>(student1, HttpStatus.OK);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Student> findStudent(@PathVariable int id){
        Student student1 = service.findStudent(id);
        return new ResponseEntity<>(student1, HttpStatus.OK);
    }

}
