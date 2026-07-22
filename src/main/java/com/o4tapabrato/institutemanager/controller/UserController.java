package com.o4tapabrato.institutemanager.controller;

import com.o4tapabrato.institutemanager.entity.User;
import com.o4tapabrato.institutemanager.entity.UserEntity;
import com.o4tapabrato.institutemanager.service.UserEntityService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    UserEntityService userEntityService;

    @GetMapping("/profile")
    public ResponseEntity<?> getUserData(){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        UserEntity user = userEntityService.findByUsername(username);
        if(user != null){
            return new ResponseEntity<>(user,HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/edit-profile")
    public ResponseEntity<?> editProfile(@RequestBody User user){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        UserEntity savedUser = userEntityService.findByUsername(username);
        if(savedUser == null){
            return new ResponseEntity<>("No such user !!!", HttpStatus.NOT_FOUND);
        }
        else{
            savedUser.setUsername(user.getUsername());
            savedUser.setPassword(user.getPassword());
            savedUser.setEmailId(user.getEmailId());
            userEntityService.saveUser(savedUser);
            return new ResponseEntity<>("Successfully updated details", HttpStatus.OK);
        }
    }
}
