package com.college.course;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    @Autowired
    CourseRepository courseRepository;

    public Course saveCourse(Course course){
        if (course==null)
            return new Course(0,"NA","NA","NA");

        Course saveCourse = courseRepository.save(course);
        return saveCourse;
    }


    public Course getCourse(int id){
        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Course not found"));
        return course;
    }

}
