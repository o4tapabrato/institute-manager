package com.o4tapabrato.institutemanager.controller;

import com.o4tapabrato.institutemanager.dto.StudentInfoDto;
import com.o4tapabrato.institutemanager.entity.EnrollmentRecord;
import com.o4tapabrato.institutemanager.entity.Student;
import com.o4tapabrato.institutemanager.entity.enums.UserStatus;
import com.o4tapabrato.institutemanager.service.*;
import io.jsonwebtoken.ExpiredJwtException;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private UserEntityService userEntityService;

    @Autowired
    private CourseService courseService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private EnrollmentRecordService enrollmentRecordService;

    @GetMapping("/get-data")
    public ResponseEntity<?> getStudentData(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        try{
            Student student = (Student) userEntityService.findByUsername(username);
            StudentInfoDto response = new StudentInfoDto(student);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        catch(ClassCastException e) {
            return new ResponseEntity<>("User type mismatch", HttpStatus.BAD_REQUEST);
        }
        catch (UsernameNotFoundException e) {
            return new ResponseEntity<>("Invalid username !!!", HttpStatus.NOT_FOUND);
        }
        catch (ExpiredJwtException e) {
            return new ResponseEntity<>("Session timed out !!!", HttpStatus.GATEWAY_TIMEOUT);
        }
        catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Internal Server Error !!!", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/enroll/{courseId}")
    public ResponseEntity<?> enrollInCourse(@PathVariable ObjectId courseId){
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            Student student = (Student) userEntityService.findByUsername(username);

            if(student.getStatus() != UserStatus.VERIFIED) {
                return new ResponseEntity<>("You are not verified yet, contact authorities !!!", HttpStatus.FORBIDDEN);
            }

            studentService.sendEnrollRequest(student.getId(), courseId);
            return new ResponseEntity<>("Enroll request sent successfully !!!", HttpStatus.OK);
        }
        catch(DuplicateKeyException e) {
            return new ResponseEntity<>("Already requested !!!", HttpStatus.ALREADY_REPORTED);
        }
        catch (UsernameNotFoundException e) {
            return new ResponseEntity<>("Invalid username !!!", HttpStatus.NOT_FOUND);
        }
        catch (ClassCastException e) {
            return new ResponseEntity<>("User type mismatch !!!", HttpStatus.BAD_REQUEST);
        }
        catch (Exception e) {
            e.printStackTrace();
            return  new ResponseEntity<>("Internal server error !!!", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/my-courses")
    public ResponseEntity<?> getMyCourses(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();


        //getting the student data to find the student id
        try{
            Student student = (Student) userEntityService.findByUsername(username);

            if(student == null) {
                return new ResponseEntity<>("USer not found", HttpStatus.NOT_FOUND);
            }

            List <EnrollmentRecord> records = enrollmentRecordService.getActiveRecordsByStudentId(student.getId());
            return new ResponseEntity<>(records, HttpStatus.OK);
        }
        catch (ClassCastException e) {
            return new ResponseEntity<>("Invalid user type !!!", HttpStatus.BAD_REQUEST);
        }
        catch (Exception e) {
            return new ResponseEntity<>("Internal server error", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
