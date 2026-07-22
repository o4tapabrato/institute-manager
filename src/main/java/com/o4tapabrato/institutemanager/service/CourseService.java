package com.o4tapabrato.institutemanager.service;

import com.o4tapabrato.institutemanager.entity.Course;
import com.o4tapabrato.institutemanager.entity.Degree;
import com.o4tapabrato.institutemanager.entity.EnrollmentRecord;
import com.o4tapabrato.institutemanager.entity.Semester;
import com.o4tapabrato.institutemanager.entity.enums.CourseStatus;
import com.o4tapabrato.institutemanager.exception.CourseNotFoundException;
import com.o4tapabrato.institutemanager.exception.DegreeNotFoundException;
import com.o4tapabrato.institutemanager.exception.SemesterNotFoundException;
import com.o4tapabrato.institutemanager.queries.CourseQueryBuilder;
import com.o4tapabrato.institutemanager.repository.CourseRepository;
import com.o4tapabrato.institutemanager.repository.DegreeRepository;
import com.o4tapabrato.institutemanager.repository.EnrollmentRecordRepository;
import com.o4tapabrato.institutemanager.repository.SemesterRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Component
public class CourseService {

    @Autowired
    private MongoTemplate mongoTemplate;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private EnrollmentRecordRepository enrollmentRecordRepository;

    @Autowired
    private SemesterRepository semesterRepository;

    @Autowired
    private DegreeRepository degreeRepository;

    public void saveEntry(Course course){
        courseRepository.save(course);
    }

    public Course findByCourseName(String name){
        return courseRepository.findByName(name);
    }

    public Course findById(ObjectId id) throws CourseNotFoundException {
        Optional<Course> course = courseRepository.findById(id);
        if(course.isEmpty()){
            throw new CourseNotFoundException("Course id invalid !!!");
        }
        else{
            return course.get();
        }
    }

    public void saveNewCourse(Course course){
        Optional<Semester> sem = semesterRepository.findById(course.getSemesterId());
        Optional<Degree> degree = degreeRepository.findById(course.getDegreeId());

        if(sem.isEmpty()) {
            throw new SemesterNotFoundException("No such semester");
        }

        if(degree.isEmpty()) {
            throw new DegreeNotFoundException("No such degree");
        }

        courseRepository.save(course);
    }

//    @Transactional
    public void deleteCourse(ObjectId courseId) throws UnsupportedOperationException, IllegalArgumentException {
        Optional<Course> course = courseRepository.findById(courseId);
        if(course.isEmpty()) {
            throw new IllegalArgumentException("Invalid course Id !!!");
        }
        if(course.get().getStatus() != CourseStatus.ARCHIVED) {
            throw new UnsupportedOperationException("Cannot delete courses which are not archived !!!");
        }
        //delete the course and all the enrollment records
        enrollmentRecordRepository.deleteAllByCourseId(courseId);
        courseRepository.deleteById(courseId);

    }

    public Page<Course> getCourses(
            ObjectId degreeId,
            ObjectId semesterId,
            ObjectId facultyId,
            CourseStatus status,
            Pageable pageable
    ) {
        Query query = CourseQueryBuilder.build(
                degreeId, semesterId, facultyId, status
        );

        long total = mongoTemplate.count(query, Course.class);
        query.with(pageable);

        return new PageImpl<>(
                mongoTemplate.find(query, Course.class),
                pageable,
                total
        );
    }

//    public void enrollStudent(Course course,Student student){
//        course.getStudentsEnrolled().add(student);
//        courseRepository.save(course);
//    }
//
//    public void enrollStudent(Course course, List<Student> studentList){
//        course.getStudentsEnrolled().addAll(studentList);
//        courseRepository.save(course);
//    }
//
//    public void enrollStudent(Course course, ObjectId studentId) throws Exception{
//        Optional<Student> student = studentRepository.findById(studentId);
//        if(!student.isEmpty()){
//            course.getStudentsEnrolled().add(student.get());
//        }
//        throw new Exception("Student does not exist");
//    }
//
//    public void initCourse(Course course){
//        int currRoll = 1;
//        List<Student> students = course.getStudentsEnrolled();
//        List<StudentInfoDto> studentsInfo = new ArrayList<>();
//        for(Student student : students){
//            studentsInfo.add(new StudentInfoDto(student));
//        }
//        //sorting the list of students enrolled to assign the roll number
//        studentsInfo.sort(Comparator.comparing(StudentInfoDto::getName, String.CASE_INSENSITIVE_ORDER));
//        Map<Integer, StudentInfoDto> studentList = new HashMap<>();
//        for(StudentInfoDto studentInfo : studentsInfo){
//            studentList.put(currRoll, studentInfo);
//            currRoll ++;
//        }
//        course.setStudentList(studentList);
//        courseRepository.save(course);
//    }
//
//    public void deleteCourseById(ObjectId courseId) throws Exception{
//        /*
//        Simply deleting the course will not work here as the students contain a reference to the course
//        that will be deleted, so we must remove the course reference of the course to be deleted from each
//        student who enrolled for the course...
//         */
//        Optional <Course> course = courseRepository.findById(courseId);
//
//        if(course.isEmpty()){
//            throw new Exception("No such course exists");
//        }
//        List <Student> studentsUpdate = course.get().getStudentsEnrolled();
//
//        //iterate through the list and delete the course reference from each student enrolled
////        for(Student s : studentsUpdate){
////            s.getCourseList().removeIf(c -> c.getId().equals(course.get().getId()));
////            studentRepository.save(s);
////        }
//
//        courseRepository.deleteById(courseId);
//    }
}
