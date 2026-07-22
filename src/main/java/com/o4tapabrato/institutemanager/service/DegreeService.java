package com.o4tapabrato.institutemanager.service;

import com.o4tapabrato.institutemanager.entity.Degree;
import com.o4tapabrato.institutemanager.entity.Semester;
import com.o4tapabrato.institutemanager.entity.enums.DegreeStatus;
import com.o4tapabrato.institutemanager.exception.DegreeNotFoundException;
import com.o4tapabrato.institutemanager.exception.ImmutableEntityException;
import com.o4tapabrato.institutemanager.queries.DegreeQueryBuilder;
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

import java.util.List;
import java.util.Optional;
import java.util.UnknownFormatConversionException;

@Component
public class DegreeService {

    @Autowired
    private MongoTemplate mongoTemplate;

    @Autowired
    private DegreeRepository degreeRepository;

    @Autowired
    private SemesterRepository semesterRepository;

    @Autowired
    private SemesterService semesterService;

    public Degree findDegreeById(ObjectId degreeId) throws DegreeNotFoundException {
        Optional<Degree> degree = degreeRepository.findById(degreeId);

        if(degree.isEmpty()) {
            throw new DegreeNotFoundException("Invalid degree id !!!");
        }

        return degree.get();
    }

    public Degree findDegreeByName(String degreeName) throws DegreeNotFoundException{
        Degree degree = degreeRepository.findByDegreeName(degreeName);

        if(degree == null) {
            throw new DegreeNotFoundException("Degree not found !!!");
        }

        return degree;
    }

    public void saveDegree(Degree degree) {
        degreeRepository.save(degree);
    }

    public void saveNewDegree(Degree degree) {
        degreeRepository.save(degree);
    }

    @Transactional
    public void deleteDegree(ObjectId degreeId) throws IllegalArgumentException, UnsupportedOperationException {
        Optional<Degree> degree = degreeRepository.findById(degreeId);
        if(degree.isEmpty()) {
            throw new IllegalArgumentException("Degree doesnot exist !!!");
        }
        if(degree.get().getStatus() == DegreeStatus.ACTIVE || degree.get().getStatus() == DegreeStatus.INACTIVE) {
            throw new UnknownFormatConversionException("Cannot delete active or inactive degree !!!");
        }
        //gather all the semester under the degrees
        List<Semester> semesters = semesterRepository.findAllByDegreeId(degreeId);

        //delete every semester along with courses under it
        try{
            for(Semester semester: semesters) {
                semesterService.deleteSemester(semester.getId());
            }
            degreeRepository.deleteById(degreeId);
        }
        catch (Exception e) {
            throw new ImmutableEntityException("Some semester or course could not be deleted because it is active !!!");
        }

    }

    public Page<Degree> getDegreesForAdmin(
            DegreeStatus status,
            String session,
            String search,
            Pageable pageable
    ) {

        Query query = DegreeQueryBuilder.build(
                status,
                session,
                search
        );

        long total = mongoTemplate.count(query, Degree.class);

        query.with(pageable);

        List<Degree> degrees =
                mongoTemplate.find(query, Degree.class);

        return new PageImpl<>(degrees, pageable, total);
    }
}
