package com.o4tapabrato.institutemanager.dto;

import com.o4tapabrato.institutemanager.entity.Student;
import org.bson.types.ObjectId;

import java.time.Instant;

public class StudentInfoDto {
    private String studentId;
    private String firstName;
    private String lastName;
    private String phoneNo;
    private String fatherName;
    private String address;
    private String motherName;
    private Instant dateOfBirth;

    //There must always be a no-argument constructor to be used by mongo db
    public StudentInfoDto(){}

    public StudentInfoDto(Student student) {
        this.studentId = student.getId().toString();
        this.firstName = student.getFirstName();
        this.lastName = student.getLastName();
        this.phoneNo = student.getPhoneNo();
        this.fatherName = student.getFatherName();
        this.address = student.getAddress();
        this.motherName = student.getMotherName();
        this.dateOfBirth = student.getDateOfBirth();
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public String getFatherName() {
        return fatherName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getMotherName() {
        return motherName;
    }

    public void setMotherName(String motherName) {
        this.motherName = motherName;
    }

    public Instant getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(Instant dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
}
