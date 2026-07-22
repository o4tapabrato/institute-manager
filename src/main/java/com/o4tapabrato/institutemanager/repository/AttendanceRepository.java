package com.o4tapabrato.institutemanager.repository;

import com.o4tapabrato.institutemanager.entity.Attendance;
import com.o4tapabrato.institutemanager.entity.enums.WorkingDays;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface AttendanceRepository extends MongoRepository<Attendance, ObjectId> {

    List<Attendance> findByStudentId(ObjectId studentId);
    List<Attendance> findByLectureId(ObjectId lectureId);
    List<Attendance> findByDay(WorkingDays day);

}
