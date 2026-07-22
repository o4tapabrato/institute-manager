package com.o4tapabrato.institutemanager.service;

import com.o4tapabrato.institutemanager.entity.EnrollmentRecord;
import com.o4tapabrato.institutemanager.entity.enums.EnrollmentStatus;
import com.o4tapabrato.institutemanager.exception.RecordNotFoundException;
import com.o4tapabrato.institutemanager.queries.EnrollmentRecordQueryBuilder;
import com.o4tapabrato.institutemanager.repository.EnrollmentRecordRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class EnrollmentRecordService {

    @Autowired
    private EnrollmentRecordRepository enrollmentRecordRepository;

    @Autowired
    private MongoTemplate mongoTemplate;

    public EnrollmentRecord findById(ObjectId id) throws RecordNotFoundException {
        Optional<EnrollmentRecord> record = enrollmentRecordRepository.findById(id);
        if(record.isEmpty()) {
            throw new RecordNotFoundException("No record exists !!!");
        }
        return record.get();
    }

    public List<EnrollmentRecord> getRecordsByStudentId(ObjectId studentId) {
        List<EnrollmentRecord> records = enrollmentRecordRepository.findAllByStudentId(studentId);
        return records;
    }

    public List<EnrollmentRecord> getRecordsByCourseId(ObjectId courseId) {
        List<EnrollmentRecord> records = enrollmentRecordRepository.findAllByCourseId(courseId);
        return records;
    }

    public List<EnrollmentRecord> getActiveRecordsByCourseId(ObjectId courseId) {
        return enrollmentRecordRepository.findAllByCourseIdAndStatus(courseId, EnrollmentStatus.ACTIVE);
    }

    public List<EnrollmentRecord> getActiveRecordsByStudentId(ObjectId studentId) {
        return enrollmentRecordRepository.findAllByStudentIdAndStatus(studentId, EnrollmentStatus.ACTIVE);
    }

    public List<EnrollmentRecord> getPendingRecordsByCourseId(ObjectId courseId) {
        return enrollmentRecordRepository.findAllByCourseIdAndStatus(courseId, EnrollmentStatus.PENDING);
    }

    public List<EnrollmentRecord> getPendingRecordsByStudentId(ObjectId studentId) {
        return enrollmentRecordRepository.findAllByStudentIdAndStatus(studentId, EnrollmentStatus.PENDING);
    }

    public void saveRecord(EnrollmentRecord record) {
        enrollmentRecordRepository.save(record);
    }

    public void saveNewRecord(EnrollmentRecord record) {
        enrollmentRecordRepository.save(record);
    }

    public Page<EnrollmentRecord> getEnrollmentRecords(
            String studentId,
            String courseId,
            EnrollmentStatus status,
            Pageable pageable
    ) {

        Query query = EnrollmentRecordQueryBuilder.build(
                studentId,
                courseId,
                status
        );

        long total = mongoTemplate.count(query, EnrollmentRecord.class);

        query.with(pageable);

        List<EnrollmentRecord> records =
                mongoTemplate.find(query, EnrollmentRecord.class);

        return new PageImpl<>(records, pageable, total);
    }
}
