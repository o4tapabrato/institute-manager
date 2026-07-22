package com.o4tapabrato.institutemanager.queries;

import com.o4tapabrato.institutemanager.entity.enums.SemesterStatus;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

public class SemesterQueryBuilder {
    public static Query build(
            SemesterStatus status,
            String degreeId,
            String search
    ) {

        Query query = new Query();

        if (status != null) {
            query.addCriteria(
                    Criteria.where("status").is(status)
            );
        }

        if (degreeId != null && !degreeId.isBlank()) {
            query.addCriteria(
                    Criteria.where("degreeId").is(degreeId)
            );
        }

        if (search != null && !search.isBlank()) {
            query.addCriteria(
                    new Criteria().orOperator(
                            Criteria.where("name")
                                    .regex(search, "i"),
                            Criteria.where("code")
                                    .regex(search, "i")
                    )
            );
        }

        return query;
    }
}
