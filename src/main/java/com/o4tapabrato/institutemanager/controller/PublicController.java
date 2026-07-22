package com.o4tapabrato.institutemanager.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.o4tapabrato.institutemanager.dto.AuthDto;
import com.o4tapabrato.institutemanager.entity.Faculty;
import com.o4tapabrato.institutemanager.entity.Student;
import com.o4tapabrato.institutemanager.entity.User;
import com.o4tapabrato.institutemanager.entity.UserEntity;
import com.o4tapabrato.institutemanager.entity.enums.UserStatus;
import com.o4tapabrato.institutemanager.service.UserDetailService;
import com.o4tapabrato.institutemanager.service.UserEntityService;
import com.o4tapabrato.institutemanager.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.InputMismatchException;

@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private UserEntityService userEntityService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailService userDetailService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @GetMapping("/health-check")
    public String healthCheck(){
        return "Server is running properly";
    }

    @PostMapping("/create/{entityType}")
    public ResponseEntity<?> createEntity(@RequestBody JsonNode requestEntity, @PathVariable String entityType) {
        try {
            UserEntity entity = switch (entityType) {
                case "user" -> mapper.convertValue(requestEntity, User.class);
                case "faculty" -> mapper.convertValue(requestEntity, Faculty.class);
                case "student" -> mapper.convertValue(requestEntity, Student.class);
                default -> throw new InputMismatchException("Invalid entity type !!!");
            };
            entity.setStatus(UserStatus.PENDING);
            userEntityService.saveNewUser(entity);
            return new ResponseEntity<>("User created successfully", HttpStatus.CREATED);
        }
        catch(IllegalArgumentException e) {
            e.printStackTrace();
            return new ResponseEntity<>("Invalid input format !!!", HttpStatus.BAD_REQUEST);
        }
        catch (ClassCastException e) {
            return new ResponseEntity<>("Invalid format !!!", HttpStatus.BAD_REQUEST);
        }
        catch (InputMismatchException e) {
            return new ResponseEntity<>(e.toString(), HttpStatus.BAD_REQUEST);
        }
        catch(DuplicateKeyException e) {
            return new ResponseEntity<>("Username already exists !!!", HttpStatus.CONFLICT);
        }
        catch (Exception e) {
            return new ResponseEntity<>("Internal server error !!!", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> userLogin(@RequestBody AuthDto user) {
        try{
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(user.getUserName(), user.getPassword()));
            UserDetails userDetails = userDetailService.loadUserByUsername(user.getUserName());
            String jwt = jwtUtil.generateToken(userDetails.getUsername());
            return new ResponseEntity<>(jwt, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>("Incorrect username or password", HttpStatus.BAD_REQUEST);
        }
    }
}
