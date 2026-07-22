package com.o4tapabrato.institutemanager.entity;

import com.o4tapabrato.institutemanager.entity.enums.CourseStatus;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.lang.NonNull;

import java.time.Instant;

@Document(collection = "courses")
public class Course {
    @Id
    private ObjectId id;

    @Indexed(unique = true)
    private String name;

    @Indexed
    private ObjectId degreeId;

    @Indexed
    private ObjectId semesterId;

    @Indexed
    @NonNull
    private ObjectId facultyId;

    private String description;

    private String imageUrl;

    private Instant createdAt;

    private ObjectId createdBy;

    private Instant startAt;

    private Instant endAt;

    private long capacity;

    private long studentCount;

    private Instant lastUpdatedAt;

    private ObjectId lastUpdatedBy;

    private Integer credits;

    @Indexed
    private CourseStatus status;

    public Course() {}

    public Course(ObjectId userId, long capacity) {
        this.createdAt = Instant.now();
        this.createdBy = userId;
        this.status = CourseStatus.INACTIVE;
        this.capacity = capacity;
    }

    public boolean hasAvailableSeats() {
        return studentCount < capacity;
    }

    public void incrementStudentCount() {
        if (hasAvailableSeats())
            this.studentCount++;
    }

    public void decrementStudentCount() {
        if (studentCount > 0)
            this.studentCount--;
    }


    //getters and setters
    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public ObjectId getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(ObjectId createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getStartAt() {
        return startAt;
    }

    public void setStartAt(Instant startAt) {
        this.startAt = startAt;
    }

    public Instant getEndAt() {
        return endAt;
    }

    public void setEndAt(Instant endAt) {
        this.endAt = endAt;
    }

    public long getCapacity() {
        return capacity;
    }

    public void setCapacity(long capacity) {
        this.capacity = capacity;
    }

    public long getStudentCount() {
        return studentCount;
    }

    public void setStudentCount(long studentCount) {
        this.studentCount = studentCount;
    }

    public Instant getLastUpdatedAt() {
        return lastUpdatedAt;
    }

    public void setLastUpdatedAt(Instant lastUpdatedAt) {
        this.lastUpdatedAt = lastUpdatedAt;
    }

    public ObjectId getLastUpdatedBy() {
        return lastUpdatedBy;
    }

    public void setLastUpdatedBy(ObjectId lastUpdatedBy) {
        this.lastUpdatedBy = lastUpdatedBy;
    }

    public CourseStatus getStatus() {
        return status;
    }

    public void setStatus(CourseStatus status) {
        this.status = status;
    }

    public ObjectId getDegreeId() {
        return degreeId;
    }

    public void setDegreeId(ObjectId degreeId) {
        this.degreeId = degreeId;
    }

    public ObjectId getSemesterId() {
        return semesterId;
    }

    public void setSemesterId(ObjectId semesterId) {
        this.semesterId = semesterId;
    }

    public Integer getCredits() {
        return credits;
    }

    public void setCredits(Integer credits) {
        this.credits = credits;
    }

    public ObjectId getFacultyId() {
        return facultyId;
    }

    public void setFacultyId(ObjectId facultyId) {
        this.facultyId = facultyId;
    }
}