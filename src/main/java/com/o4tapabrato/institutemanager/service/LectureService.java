package com.o4tapabrato.institutemanager.service;

import com.o4tapabrato.institutemanager.entity.Lecture;
import com.o4tapabrato.institutemanager.entity.enums.LectureStatus;
import com.o4tapabrato.institutemanager.entity.enums.WorkingDays;
import com.o4tapabrato.institutemanager.repository.LectureRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class LectureService {

    @Autowired
    private LectureRepository lectureRepository;

    public void saveLecture(Lecture lecture) {
        lectureRepository.save(lecture);
    }

    public List<Lecture> findLecturesByFacultyId(ObjectId facultyId) {
        List<Lecture> lectures = lectureRepository.findAllByFacultyId(facultyId);
        return  lectures;
    }

    public List<Lecture> findLecturesByCourseId(ObjectId courseId) {
        return lectureRepository.findAllByCourseId(courseId);
    }

    public List<Lecture> findLecturesByStatus(LectureStatus status) {
        return lectureRepository.findAllByStatus(status);
    }

    public List<Lecture> findLecturesToday(WorkingDays day) {
        return lectureRepository.findAllByDay(day);
    }

}
