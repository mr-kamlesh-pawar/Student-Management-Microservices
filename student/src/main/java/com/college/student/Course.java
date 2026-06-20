package com.college.student;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Course {
    Integer id;
    String courseName;
    String courseFees;
    String academicYear;
}
