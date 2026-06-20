package com.college.student;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name="course-service")
public interface CourseClient {

    @GetMapping("/courses/{id}")
    public Course getCourseByID(@PathVariable int id);

    @PostMapping("/courses/save")
    public Course saveCourse(@RequestBody Course course);

}
