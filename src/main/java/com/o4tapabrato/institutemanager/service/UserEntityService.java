package com.o4tapabrato.institutemanager.service;

import com.o4tapabrato.institutemanager.entity.UserEntity;
import com.o4tapabrato.institutemanager.entity.enums.UserStatus;
import com.o4tapabrato.institutemanager.queries.UserQueryBuilder;
import com.o4tapabrato.institutemanager.repository.UserEntityRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserEntityService {

    @Autowired
    private MongoTemplate mongoTemplate;

    @Autowired
    private UserEntityRepository userEntityRepository;

    //for encoding the password
    private static PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserEntity findByUsername(String username) throws UsernameNotFoundException {
        UserEntity user = userEntityRepository.findByUsername(username);
        if(user == null) {
            throw new UsernameNotFoundException("User doesnot exist !!!");
        }
        return user;
    }

    public void saveNewUser(UserEntity user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userEntityRepository.save(user);
    }

    public void saveUser(UserEntity user){

        //check if password is already encoded
        if(user.getPassword() != null && !user.getPassword().startsWith("$2a$")){
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        userEntityRepository.save(user);
    }

    public void deleteById(ObjectId userId) throws Exception {
        try{
            userEntityRepository.deleteById(userId);
        }
        catch (Exception e){
            throw new Exception(e.toString());
        }
    }

    public Page<UserEntity> getUsersForAdmin(
            String role,
            UserStatus status,
            String search,
            Pageable pageable
    ) {

        Query query = UserQueryBuilder.build(role, status, search);

        long total = mongoTemplate.count(query, UserEntity.class);

        query.with(pageable);

        List<UserEntity> users =
                mongoTemplate.find(query, UserEntity.class);

        return new PageImpl<>(users, pageable, total);
    }
}
