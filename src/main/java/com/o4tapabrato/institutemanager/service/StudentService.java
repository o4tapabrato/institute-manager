package com.o4tapabrato.institutemanager.service;

import com.o4tapabrato.institutemanager.entity.EnrollmentRecord;
import com.o4tapabrato.institutemanager.repository.CourseRepository;
import com.o4tapabrato.institutemanager.repository.EnrollmentRecordRepository;
import com.o4tapabrato.institutemanager.repository.UserEntityRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class StudentService {

    @Autowired
    private UserEntityRepository userEntityRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private EnrollmentRecordRepository enrollmentRecordRepository;

    public void sendEnrollRequest(ObjectId studentId, ObjectId courseId) {
        EnrollmentRecord record = new EnrollmentRecord(studentId, courseId);
        enrollmentRecordRepository.save(record);
    }
}
