package com.o4tapabrato.institutemanager.dto;

import com.o4tapabrato.institutemanager.entity.Course;
import com.o4tapabrato.institutemanager.entity.Student;

public class CourseStudentDto {
    private Student student;
    private Course course;

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }
}
