package com.o4tapabrato.institutemanager.repository;

import com.o4tapabrato.institutemanager.entity.Semester;
import com.o4tapabrato.institutemanager.entity.enums.SemesterStatus;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface SemesterRepository extends MongoRepository<Semester, ObjectId> {

    List<Semester> findAllByDegreeId(ObjectId degreeId);

    List<Semester> findAllBySemesterNumber(int semesterNumber);

    List<Semester> findAllBySession(String session);

    List<Semester> findAllByStatus(SemesterStatus status);
}
