package com.o4tapabrato.institutemanager.repository;

import com.o4tapabrato.institutemanager.entity.Course;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CourseRepository extends MongoRepository<Course, ObjectId> {
    Course findByName(String name);
    void deleteAllBySemesterId(ObjectId semesterId);
    List<Course> findAllBySemesterId(ObjectId semesterId);
    List<Course> findAllByFacultyId(ObjectId facultyId);
}
