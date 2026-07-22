package com.o4tapabrato.institutemanager.controller;

import com.o4tapabrato.institutemanager.entity.Course;
import com.o4tapabrato.institutemanager.entity.EnrollmentRecord;
import com.o4tapabrato.institutemanager.entity.Lecture;
import com.o4tapabrato.institutemanager.entity.UserEntity;
import com.o4tapabrato.institutemanager.entity.enums.EnrollmentStatus;
import com.o4tapabrato.institutemanager.service.CourseService;
import com.o4tapabrato.institutemanager.service.EnrollmentRecordService;
import com.o4tapabrato.institutemanager.service.LectureService;
import com.o4tapabrato.institutemanager.service.UserEntityService;
import io.jsonwebtoken.ExpiredJwtException;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/faculty")
public class FacultyController {

    @Autowired
    private UserEntityService userEntityService;

    @Autowired
    private LectureService lectureService;

    @Autowired
    private CourseService courseService;

    @Autowired
    private EnrollmentRecordService enrollmentRecordService;

    @GetMapping("/get-data")
    public ResponseEntity<?> getData() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();

        UserEntity user = userEntityService.findByUsername(userName);

        if(user == null) {
            return new ResponseEntity<>("User not found !!!", HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @PostMapping("/create-lecture/{courseId}")
    public ResponseEntity<?> createLecture(@RequestBody Lecture lecture, @PathVariable ObjectId courseId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();

        UserEntity user = userEntityService.findByUsername(userName);

        if(user == null) {
            return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
        }

        else {
            lecture.setCourseId(courseId);
            lecture.setFacultyId(user.getId());
            lectureService.saveLecture(lecture);
            return new ResponseEntity<>("Lecture saved successfully !!!", HttpStatus.CREATED);
        }
    }

    @GetMapping("/get-courses")
    public ResponseEntity<?> getCourses(@RequestParam(defaultValue = "0") int page,
                                        @RequestParam(defaultValue = "10") int size) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();

            Pageable pageable = PageRequest.of(page, size);

            UserEntity faculty = userEntityService.findByUsername(username);
            Page<Course> courses = courseService.getCourses(null, null, faculty.getId(), null, pageable);
            return new ResponseEntity<>(courses, HttpStatus.OK);
        }
        catch (ExpiredJwtException e) {
            return new ResponseEntity<>("Please re-login", HttpStatus.FORBIDDEN);
        }

        catch (Exception e) {
            return new ResponseEntity<>("Internal server error", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/active-student-list/{courseId}")
    public ResponseEntity<?> getActiveStudentList(
            @PathVariable ObjectId courseId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        try {
            Pageable pageable = PageRequest.of(page, size);
            Page<EnrollmentRecord> records = enrollmentRecordService.getEnrollmentRecords(null, courseId.toString(), EnrollmentStatus.ACTIVE, pageable);
            return new ResponseEntity<>(records, HttpStatus.OK);
        }
        catch (ExpiredJwtException e) {
            return new ResponseEntity<>("Please re-login", HttpStatus.FORBIDDEN);
        }

        catch (Exception e) {
            return new ResponseEntity<>("Internal server error", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
