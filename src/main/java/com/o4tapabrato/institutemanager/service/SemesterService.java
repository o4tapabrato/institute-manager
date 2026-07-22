package com.o4tapabrato.institutemanager.service;

import com.o4tapabrato.institutemanager.entity.Course;
import com.o4tapabrato.institutemanager.entity.Degree;
import com.o4tapabrato.institutemanager.entity.Semester;
import com.o4tapabrato.institutemanager.entity.enums.SemesterStatus;
import com.o4tapabrato.institutemanager.exception.DegreeNotFoundException;
import com.o4tapabrato.institutemanager.exception.ImmutableEntityException;
import com.o4tapabrato.institutemanager.queries.SemesterQueryBuilder;
import com.o4tapabrato.institutemanager.repository.CourseRepository;
import com.o4tapabrato.institutemanager.repository.DegreeRepository;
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

import javax.naming.LimitExceededException;
import java.util.List;
import java.util.Optional;

@Component
public class SemesterService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private SemesterRepository semesterRepository;

    @Autowired
    private DegreeRepository degreeRepository;

    @Autowired
    private CourseService courseService;

    @Autowired
    private MongoTemplate mongoTemplate;

    //Transactions are not supported for free, so currently disabled
//    @Transactional
    public void saveNewSemester(Semester semester) throws DegreeNotFoundException, LimitExceededException {
        Optional<Degree> degree = degreeRepository.findById(semester.getDegreeId());
        if(degree.isEmpty()) {
            throw new DegreeNotFoundException("Invalid degree id !!!");
        }
        if(degree.get().getMaxSemesterCount() == degree.get().getSemesterCount()) {
            throw new LimitExceededException("Maximum semester limit reached !!!");
        }
        degree.get().incrementSemesterCount();
        semesterRepository.save(semester);
        degreeRepository.save(degree.get());
    }

    public void saveSemester(Semester semester) throws UnsupportedOperationException, IllegalArgumentException {
        Optional<Semester> savedSemester = semesterRepository.findById(semester.getId());
        if(savedSemester.isEmpty()){
            throw new IllegalArgumentException("Semester not found !!!");
        }
        if(! semester.getDegreeId().toString().equals(savedSemester.get().getDegreeId().toString())) {
            throw new UnsupportedOperationException("Cannot update degreeId, consider deleting and recreating !!!");
        }
        semesterRepository.save(semester);
    }

//    @Transactional
    public void deleteSemester(ObjectId semesterId) throws UnsupportedOperationException, IllegalArgumentException{
        Optional<Semester> semester = semesterRepository.findById(semesterId);

        if(semester.isEmpty()) {
            throw new IllegalArgumentException("Invalid semester id !!!");
        }

        if(semester.get().getStatus() == SemesterStatus.INACTIVE || semester.get().getStatus() == SemesterStatus.ARCHIVED) {
            Optional <Degree> degree = degreeRepository.findById(semester.get().getDegreeId());
            if(degree.isPresent()) {
                degree.get().decrementSemesterCount();
                degreeRepository.save(degree.get());
            }
            List<Course> courses = courseRepository.findAllBySemesterId(semesterId);
            try {
                for(Course course : courses) {
                    courseService.deleteCourse(course.getId());
                }
            }
            catch (Exception e) {
                throw new ImmutableEntityException("Some courses could not be deleted as is is not archived !!!");
            }
            semesterRepository.deleteById(semesterId);
        }
        else {
            throw new UnsupportedOperationException("Cannot delete active or ended semesters");
        }
    }

    public Page<Semester> getSemestersForAdmin(SemesterStatus status, String degreeId, String search, Pageable pageable) {
        Query query = SemesterQueryBuilder.build(
                status,
                degreeId,
                search
        );

        long total = mongoTemplate.count(query, Semester.class);

        query.with(pageable);

        List<Semester> semesters =
                mongoTemplate.find(query, Semester.class);

        return new PageImpl<>(semesters, pageable, total);
    }
}
