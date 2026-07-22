package com.o4tapabrato.institutemanager.repository;

import com.o4tapabrato.institutemanager.entity.Lecture;
import com.o4tapabrato.institutemanager.entity.enums.LectureStatus;
import com.o4tapabrato.institutemanager.entity.enums.WorkingDays;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface LectureRepository extends MongoRepository<Lecture, ObjectId> {

    List<Lecture> findAllByFacultyId(ObjectId facultyId);
    List<Lecture> findAllByStatus(LectureStatus status);
    List<Lecture> findAllByDay(WorkingDays day);
    List<Lecture> findAllByCourseId(ObjectId courseId);

}
