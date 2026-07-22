package com.o4tapabrato.institutemanager.repository;

import com.o4tapabrato.institutemanager.entity.EnrollmentRecord;
import com.o4tapabrato.institutemanager.entity.enums.EnrollmentStatus;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface EnrollmentRecordRepository extends MongoRepository<EnrollmentRecord, ObjectId> {

    List<EnrollmentRecord> findAllByStudentId(ObjectId studentId);

    List<EnrollmentRecord> findAllByCourseId(ObjectId courseId);

    List<EnrollmentRecord> findAllByStudentIdAndStatus(ObjectId studentId, EnrollmentStatus status);

    List<EnrollmentRecord> findAllByCourseIdAndStatus(ObjectId courseId, EnrollmentStatus status);

    void deleteAllByCourseId(ObjectId courseId);

}
