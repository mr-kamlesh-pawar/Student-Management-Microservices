package com.college.course;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {
    @Autowired
    CourseService courseService;

    //save course
    @PostMapping("/save")
    public ResponseEntity<Course> saveCourse(@RequestBody Course course){
        Course course1 = courseService.saveCourse(course);
    return  new ResponseEntity<>(course1, HttpStatus.OK);
    }

    //get course
    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourse(@PathVariable int id){
        Course course1 = courseService.getCourse(id);
        return  new ResponseEntity<>(course1, HttpStatus.OK);
    }


}
