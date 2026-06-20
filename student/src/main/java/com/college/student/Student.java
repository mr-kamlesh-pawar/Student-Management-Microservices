package com.college.student;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;

    String name;
    String collegeName;
    String deptName;
    Integer classroom;
    Integer courseId;

    @Transient
    Course course;

}
