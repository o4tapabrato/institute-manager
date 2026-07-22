package com.o4tapabrato.institutemanager.queries;

import com.o4tapabrato.institutemanager.entity.enums.CourseStatus;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

public class CourseQueryBuilder {

    public static Query build(
            ObjectId degreeId,
            ObjectId semesterId,
            ObjectId facultyId,
            CourseStatus status
    ) {
        Query query = new Query();

        if (degreeId != null)
            query.addCriteria(Criteria.where("degreeId").is(degreeId));

        if (semesterId != null)
            query.addCriteria(Criteria.where("semesterId").is(semesterId));

        if (facultyId != null)
            query.addCriteria(Criteria.where("facultyId").is(facultyId));

        if (status != null)
            query.addCriteria(Criteria.where("status").is(status));

        return query;
    }

}
