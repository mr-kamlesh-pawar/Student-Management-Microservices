package com.college.student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    StudentRepository repository;

    @Autowired
    CourseClient courseClient;


    public Student saveStudent(Student student){
        Student savedStudent;

        //validation
        if (student!=null){
            //save course first
            Course savedCourse= courseClient.saveCourse(student.getCourse());

            //set courseid in student
            student.setCourseId(savedCourse.getId());
            //save student
            savedStudent = repository.save(student);

            // add saved course data into savedStudent for sending res
            savedStudent.setCourse(savedCourse);

            System.out.println("Student save in DB");
        } else {
            savedStudent = new Student(0, "NA","NA","NA",0,0,null);
            System.out.println("Student data Invalid, Please try again..");
        }
        return savedStudent;

    }

    public Student findStudent(int id){
        //find student in Db
        Optional<Student> student = repository.findById(id);

        //validation
        if (student.isEmpty()){
            return new Student(0, "NA","NA","NA",0,0, null);
        }
        //get course by id using feignclient
        Course course= courseClient.getCourseByID(student.get().getId());

        //set course in student for sending response
        student.get().setCourse(course);
        return student.get();

    }


}
