package com.o4tapabrato.institutemanager.queries;

import com.o4tapabrato.institutemanager.entity.enums.EnrollmentStatus;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

public class EnrollmentRecordQueryBuilder {
    public static Query build(
            String studentId,
            String courseId,
            EnrollmentStatus status
    ) {

        Query query = new Query();

        if (studentId != null && !studentId.isBlank()) {
            query.addCriteria(
                    Criteria.where("studentId")
                            .is(new ObjectId(studentId))
            );
        }

        if (courseId != null && !courseId.isBlank()) {
            query.addCriteria(
                    Criteria.where("courseId")
                            .is(new ObjectId(courseId))
            );
        }

        if (status != null) {
            query.addCriteria(
                    Criteria.where("status").is(status)
            );
        }

        return query;
    }
}
