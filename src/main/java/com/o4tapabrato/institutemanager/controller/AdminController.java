package com.o4tapabrato.institutemanager.controller;

import com.o4tapabrato.institutemanager.entity.*;
import com.o4tapabrato.institutemanager.entity.enums.*;
import com.o4tapabrato.institutemanager.exception.CourseNotFoundException;
import com.o4tapabrato.institutemanager.exception.DegreeNotFoundException;
import com.o4tapabrato.institutemanager.exception.SemesterNotFoundException;
import com.o4tapabrato.institutemanager.service.*;
import io.jsonwebtoken.ExpiredJwtException;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserEntityService userEntityService;

    @Autowired
    private CourseService courseService;

    @Autowired
    private DegreeService degreeService;

    @Autowired
    private SemesterService semesterService;

    @Autowired
    private EnrollmentRecordService enrollmentRecordService;

    @GetMapping("/courses")
    public ResponseEntity<?> getCourses(
            @RequestParam(required = false) ObjectId degreeId,
            @RequestParam(required = false) ObjectId semesterId,
            @RequestParam(required = false) ObjectId facultyId,
            @RequestParam(required = false) CourseStatus status,
//            @RequestParam(defaultValue = "false") Boolean available,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        try {
            //getting username of the creating user
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userName = authentication.getName();

            //finding the user details of the creating user
            UserEntity user = userEntityService.findByUsername(userName);
            if (user.getStatus() != UserStatus.VERIFIED) {
                return new ResponseEntity<>("Unauthorized !!!", HttpStatus.FORBIDDEN);
            }
            Pageable pageable = PageRequest.of(page, size);

            Page<Course> courses = courseService.getCourses(
                    degreeId, semesterId, facultyId, status, pageable
            );

            return new ResponseEntity<>(courses, HttpStatus.OK);
        }
        catch (ExpiredJwtException e) {
            return new ResponseEntity<>("Please re-login", HttpStatus.FORBIDDEN);
        }

        catch (Exception e) {
            return new ResponseEntity<>("Internal server error", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/create-new-course")
    public ResponseEntity<?> createNewCourse(@RequestBody Course course){
        try{
            //getting username of the creating user
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userName = authentication.getName();

            //finding the user details of the creating user
            UserEntity user = userEntityService.findByUsername(userName);
            if(user.getStatus() != UserStatus.VERIFIED) {
                return new ResponseEntity<>("Account not activated yet !!!", HttpStatus.FORBIDDEN);
            }

            //setting up the attributes of the course
            course.setCreatedBy(user.getId());
            course.setCreatedAt(Instant.now());
            course.setLastUpdatedAt(Instant.now());
            course.setLastUpdatedBy(user.getId());
            course.setStatus(CourseStatus.INACTIVE);

            //saving the course
            try{
                courseService.saveNewCourse(course);
                //successful working
                return new ResponseEntity<>("Course has been created successfully", HttpStatus.CREATED);
            }
            catch (DegreeNotFoundException e) {
                return new ResponseEntity<>("No such degree found with the given id", HttpStatus.NOT_FOUND);
            }
            catch (SemesterNotFoundException e) {
                return new ResponseEntity<>("No such semester found with the given id", HttpStatus.NOT_FOUND);
            }

            catch (ExpiredJwtException e) {
                return new ResponseEntity<>("Please re-login", HttpStatus.FORBIDDEN);
            }

            catch (Exception e) {
                return new ResponseEntity<>("Internal server error", HttpStatus.INTERNAL_SERVER_ERROR);
            }

        }
        catch (UsernameNotFoundException e) {
            return new ResponseEntity<>("Invalid user !!!", HttpStatus.UNAUTHORIZED);
        }
        catch(ExpiredJwtException e) {
            return new ResponseEntity<>("Session timed out !!!", HttpStatus.GATEWAY_TIMEOUT);
        }
        catch(Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Internal server error", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/get-users")
    public ResponseEntity<Page<UserEntity>> getUsers(
            @RequestParam(required = false) String role,
            @RequestParam(required = false) UserStatus status,
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "username") String sortBy,
            @RequestParam(defaultValue = "ASC") Sort.Direction direction
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(direction, sortBy)
        );

        return ResponseEntity.ok(
                userEntityService.getUsersForAdmin(
                        role,
                        status,
                        search,
                        pageable
                )
        );
    }
    @PutMapping("/validate-user/{username}")
    public ResponseEntity<?> validateUser(@PathVariable String username) {
        try {

            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//            UserDetails user = (UserDetails) authentication.getPrincipal();
            String userName = authentication.getName();
            UserEntity user = userEntityService.findByUsername(userName);

            if(user.getStatus() != UserStatus.VERIFIED) {
                return new ResponseEntity<>("Account not activated yet !!!", HttpStatus.FORBIDDEN);
            }

            UserEntity reqUser = userEntityService.findByUsername(username);
            reqUser.verifyUser();
            userEntityService.saveUser(reqUser);
            return new ResponseEntity<>("User verified successfully !!!", HttpStatus.OK);
        }
        catch(UsernameNotFoundException e) {
            return  new ResponseEntity<>("Invalid username !!!", HttpStatus.NOT_FOUND);
        }
        catch (Exception e) {
            return new ResponseEntity<>("Internal server error !!!", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/reject-verification/{username}")
    public ResponseEntity<?> rejectUserVerification(@PathVariable String username) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            UserDetails user = (UserDetails) authentication.getPrincipal();

            if(user.isEnabled()) {
                return new ResponseEntity<>("Account not activated yet !!!", HttpStatus.FORBIDDEN);
            }

            UserEntity reqUser = userEntityService.findByUsername(username);
            reqUser.rejectVerification();
            userEntityService.saveUser(reqUser);
            return new ResponseEntity<>("User verified successfully !!!", HttpStatus.OK);
        }
        catch(UsernameNotFoundException e) {
            return  new ResponseEntity<>("Invalid username !!!", HttpStatus.NOT_FOUND);
        }
        catch (Exception e) {
            return new ResponseEntity<>("Internal server error !!!", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/get-degrees")
    public ResponseEntity<?> getDegrees(
            @RequestParam(required = false) DegreeStatus status,
            @RequestParam(required = false) String session,
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "degreeName") String sortBy,
            @RequestParam(defaultValue = "ASC") Sort.Direction direction
    ) {

        try {
            Pageable pageable = PageRequest.of(
                    page,
                    size,
                    Sort.by(direction, sortBy)
            );

            return ResponseEntity.ok(
                    degreeService.getDegreesForAdmin(
                            status,
                            session,
                            search,
                            pageable
                    )
            );
        }
        catch (ExpiredJwtException e) {
            return new ResponseEntity<>("Please re-login", HttpStatus.FORBIDDEN);
        }

        catch (Exception e) {
            return new ResponseEntity<>("Internal server error", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @PutMapping("/activate-course/{courseId}")
    public ResponseEntity<?> activateCourse(@PathVariable ObjectId courseId) {

        try{
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userName = authentication.getName();

            User user = (User) userEntityService.findByUsername(userName);
            if(user.getStatus() != UserStatus.VERIFIED) {
                return new ResponseEntity<>("Account not activated yet !!!", HttpStatus.FORBIDDEN);
            }

            Course course = courseService.findById(courseId);
            course.setStatus(CourseStatus.ACTIVE);
            course.setLastUpdatedBy(user.getId());
            course.setLastUpdatedAt(Instant.now());
            courseService.saveEntry(course);

            return new ResponseEntity<>("Course activated successfully !!!", HttpStatus.OK);
        }
        catch (ClassCastException e) {
            return new ResponseEntity<>("Invalid user !!!", HttpStatus.BAD_REQUEST);
        }
        catch (CourseNotFoundException e) {
            return new ResponseEntity<>("Invalid course id", HttpStatus.NOT_FOUND);
        }
        catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Internal server error !!!", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @PostMapping("/create-degree")
    public ResponseEntity<?> createDegree(@RequestBody Degree degree) {

        if (degree.getDegreeName() == null || degree.getDegreeName().isEmpty()) {
            return ResponseEntity.badRequest().body("Degree name is required!");
        }

        try{
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userName = authentication.getName();

            User user = (User) userEntityService.findByUsername(userName);
            if (user.getStatus() != UserStatus.VERIFIED) {
                return new ResponseEntity<>("Account not activated yet !!!", HttpStatus.FORBIDDEN);
            }

            degree.setCreatedAt(Instant.now());
            degree.setLastUpdatedAt(Instant.now());
            degree.setLastUpdatedBy(user.getId());
            degree.setStatus(DegreeStatus.INACTIVE);
            degree.setCreatedBy(user.getId());

            //save the degree
            degreeService.saveNewDegree(degree);
            return new ResponseEntity<>("Degree created successfully !!!", HttpStatus.CREATED);
        }

        catch (ClassCastException e) {
            return new ResponseEntity<>("Invalid user !!!", HttpStatus.BAD_REQUEST);
        }
        catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Internal server error !!!", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/get-semesters")
    public ResponseEntity<?> getSemesters(
            @RequestParam(required = false) SemesterStatus status,
            @RequestParam(required = false) String degreeId,
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "ASC") Sort.Direction direction
    ) {
        try {
            Pageable pageable = PageRequest.of(
                    page,
                    size,
                    Sort.by(direction, sortBy)
            );

            return ResponseEntity.ok(
                    semesterService.getSemestersForAdmin(
                            status,
                            degreeId,
                            search,
                            pageable
                    )
            );
        }
        catch (ExpiredJwtException e) {
            return new ResponseEntity<>("Please re-login", HttpStatus.FORBIDDEN);
        }

        catch (Exception e) {
            return new ResponseEntity<>("Internal server error", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/create-semester")
    public ResponseEntity<?> createSemester(@RequestBody Semester semester) {
        if(semester.getSemesterNumber() == null) {
            return new ResponseEntity<>("Semester number cannot be null !!!", HttpStatus.BAD_REQUEST);
        }
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userName = authentication.getName();

            User user = (User) userEntityService.findByUsername(userName);
            if (user.getStatus() != UserStatus.VERIFIED) {
                return new ResponseEntity<>("Account not activated yet !!!", HttpStatus.FORBIDDEN);
            }

            semester.setStatus(SemesterStatus.INACTIVE);
            semester.setCreatedAt(Instant.now());
            semester.setCreatedBy(user.getId());
            semester.setLastUpdatedAt(Instant.now());
            semester.setLastUpdatedBy(user.getId());

            semesterService.saveNewSemester(semester);
            return new ResponseEntity<>("Semester created successfully !!!", HttpStatus.CREATED);
        }
        catch (ClassCastException e) {
            return new ResponseEntity<>("Invalid user !!!", HttpStatus.BAD_REQUEST);
        }
        catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Internal server error !!!", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/enrollment-requests")
    public ResponseEntity<?> getEnrollmentRecords(
            @RequestParam(required = false) String studentId,
            @RequestParam(required = false) String courseId,
            @RequestParam(required = false) EnrollmentStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "DESC") Sort.Direction direction
    ) {

        try {
            Pageable pageable = PageRequest.of(
                    page,
                    size,
                    Sort.by(direction, sortBy)
            );

            return ResponseEntity.ok(
                    enrollmentRecordService.getEnrollmentRecords(
                            studentId,
                            courseId,
                            status,
                            pageable
                    )
            );
        }
        catch (ExpiredJwtException e) {
            return new ResponseEntity<>("Please re-login", HttpStatus.FORBIDDEN);
        }

        catch (Exception e) {
            return new ResponseEntity<>("Internal server error", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @PutMapping("/resolve-enrollment/{enrollmentRecordId}/{action}")
    public ResponseEntity<?> acceptEnrollment(@PathVariable ObjectId enrollmentRecordId, @PathVariable EnrollmentStatus action) {

        String message = "";
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userName = authentication.getName();

            User user = (User) userEntityService.findByUsername(userName);
            if (user.getStatus() != UserStatus.VERIFIED) {
                return new ResponseEntity<>("Account not activated yet !!!", HttpStatus.FORBIDDEN);
            }

            EnrollmentRecord record = enrollmentRecordService.findById(enrollmentRecordId);
            if(record == null) {
                return new ResponseEntity<>("Invalid record id", HttpStatus.NOT_FOUND);
            }

            switch (action) {
                case ACTIVE:
                    record.setStatus(EnrollmentStatus.ACTIVE);
                    message = "Successfully activated the enrollment";
                    break;

                case COMPLETED:
                    record.setStatus(EnrollmentStatus.COMPLETED);
                    message = "The course has been concluded";
                    break;

                case DROPPED:
                    record.setStatus(EnrollmentStatus.DROPPED);
                    message = "Successfully dropped the enrollment request";
                    break;

                case CANCELLED:
                    if (record.getStatus() != EnrollmentStatus.PENDING) {
                        return new ResponseEntity<>("Invalid operation", HttpStatus.BAD_REQUEST);
                    }
                    record.setStatus(EnrollmentStatus.CANCELLED);
                    message = "Successfully cancelled the enrollment";
                    break;

                default:
                    record.setStatus(EnrollmentStatus.PENDING);
            }

            enrollmentRecordService.saveRecord(record);
            return new ResponseEntity<>(message, HttpStatus.OK);
        }
        catch (ClassCastException e) {
            return new ResponseEntity<>("Invalid user !!!", HttpStatus.BAD_REQUEST);
        }
        catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Internal server error !!!", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

//    @DeleteMapping("/delete-user/{userId}")
//    public ResponseEntity<?> deleteUserById(@PathVariable ObjectId userId){
//        try{
//            userService.deleteById(userId);
//            return new ResponseEntity<>("Successfully deleted user", HttpStatus.OK);
//        }
//        catch(Exception e){
//            return new ResponseEntity<>(e.toString(), HttpStatus.NOT_FOUND);
//        }
//    }

//    @GetMapping("/get-student-list/{courseId}")
//    public ResponseEntity<?> getStudentList(@PathVariable ObjectId courseId){
//        Optional<Course> course= courseService.findById(courseId);
//        if(course.isPresent()){
//            return new ResponseEntity<>(course.get().getStudentList(), HttpStatus.OK);
//        }
//        else{
//            return new ResponseEntity<>("No such course found", HttpStatus.NOT_FOUND);
//        }
//    }

//    @DeleteMapping("/delete-course/{courseId}")
//    public ResponseEntity<?> deleteCourseById(@PathVariable ObjectId courseId){
//        try{
//            courseService.deleteCourseById(courseId);
//            return new ResponseEntity<>("Course has been deleted successfully", HttpStatus.OK);
//        }
//        catch(Exception e){
//            return new ResponseEntity<>(e.toString(), HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }

//    @DeleteMapping("/delete-student/{studentId}")
//    public ResponseEntity<?> deleteStudentById(@PathVariable ObjectId studentId){
//        try{
//
//        }
//        catch(Exception e){
//            return new ResponseEntity<>(e.toString(), HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
}
