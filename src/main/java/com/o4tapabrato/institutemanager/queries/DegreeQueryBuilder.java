package com.o4tapabrato.institutemanager.queries;

import com.o4tapabrato.institutemanager.entity.enums.DegreeStatus;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class DegreeQueryBuilder {

    public static Query build(
            DegreeStatus status,
            String session,
            String search
    ) {

        List<Criteria> criteriaList = new ArrayList<>();

        if (status != null) {
            criteriaList.add(Criteria.where("status").is(status));
        }

        if (session != null && !session.trim().isEmpty()) {
            criteriaList.add(Criteria.where("session").is(session));
        }

        if (search != null && !search.trim().isEmpty()) {
            Pattern pattern = Pattern.compile(search, Pattern.CASE_INSENSITIVE);
            criteriaList.add(
                    Criteria.where("degreeName").regex(pattern)
            );
        }

        Query query = new Query();

        if (!criteriaList.isEmpty()) {
            query.addCriteria(
                    new Criteria().andOperator(criteriaList.toArray(new Criteria[0]))
            );
        }

        return query;
    }

}
