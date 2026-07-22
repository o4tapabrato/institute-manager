package com.o4tapabrato.institutemanager.queries;

import com.o4tapabrato.institutemanager.entity.enums.UserStatus;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

public class UserQueryBuilder {
    public static Query build(
            String role,
            UserStatus status,
            String search
    ) {
        Query query = new Query();

        if (role != null && !role.isBlank()) {
            query.addCriteria(Criteria.where("roles").in(role));
        }

        if (status != null) {
            query.addCriteria(Criteria.where("status").is(status));
        }

        if (search != null && !search.isBlank()) {
            query.addCriteria(new Criteria().orOperator(
                    Criteria.where("username").regex(search, "i"),
                    Criteria.where("emailId").regex(search, "i")
            ));
        }

        return query;
    }
}
