package com.o4tapabrato.institutemanager.repository;

import com.o4tapabrato.institutemanager.entity.Degree;
import com.o4tapabrato.institutemanager.entity.enums.DegreeStatus;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface DegreeRepository extends MongoRepository<Degree, ObjectId> {

    Degree findByDegreeName(String degreeName);

    List <Degree> findAllBySession(String session);

    List <Degree> findAllByStatus(DegreeStatus status);

    List<Degree> findAllBySessionAndStatus(String session, DegreeStatus status);

}
