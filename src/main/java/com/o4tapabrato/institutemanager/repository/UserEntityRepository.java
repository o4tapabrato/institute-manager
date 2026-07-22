package com.o4tapabrato.institutemanager.repository;

import com.o4tapabrato.institutemanager.entity.UserEntity;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserEntityRepository extends MongoRepository<UserEntity, ObjectId> {
    UserEntity findByUsername(String username);
}
