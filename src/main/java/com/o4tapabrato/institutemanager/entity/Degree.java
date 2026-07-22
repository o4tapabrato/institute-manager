package com.o4tapabrato.institutemanager.entity;

import com.o4tapabrato.institutemanager.entity.enums.DegreeStatus;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "degree")
public class Degree {

    @Id
    private ObjectId id;

    @Indexed(unique = true)
    private String degreeName;

    @Indexed
    private DegreeStatus status;

    @Indexed
    private String session;

    private int degreeYears;

    private Instant startAt;

    private ObjectId createdBy;

    private Instant createdAt;

    private ObjectId lastUpdatedBy;

    private Instant lastUpdatedAt;

    private int semesterCount = 0;

    private int maxSemesterCount;

    public void incrementSemesterCount() {
        this.semesterCount ++;
    }

    public void decrementSemesterCount() {
        this.semesterCount --;
    }

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getDegreeName() {
        return degreeName;
    }

    public void setDegreeName(String degreeName) {
        this.degreeName = degreeName;
    }

    public int getDegreeYears() {
        return degreeYears;
    }

    public void setDegreeYears(int degreeYears) {
        this.degreeYears = degreeYears;
    }

    public Instant getStartAt() {
        return startAt;
    }

    public void setStartAt(Instant startAt) {
        this.startAt = startAt;
    }

    public ObjectId getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(ObjectId createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public ObjectId getLastUpdatedBy() {
        return lastUpdatedBy;
    }

    public void setLastUpdatedBy(ObjectId lastUpdatedBy) {
        this.lastUpdatedBy = lastUpdatedBy;
    }

    public Instant getLastUpdatedAt() {
        return lastUpdatedAt;
    }

    public void setLastUpdatedAt(Instant lastUpdatedAt) {
        this.lastUpdatedAt = lastUpdatedAt;
    }

    public DegreeStatus getStatus() {
        return status;
    }

    public void setStatus(DegreeStatus status) {
        this.status = status;
    }

    public String getSession() {
        return session;
    }

    public void setSession(String session) {
        this.session = session;
    }

    public int getSemesterCount() {
        return semesterCount;
    }

    public void setSemesterCount(int semesterCount) {
        this.semesterCount = semesterCount;
    }

    public int getMaxSemesterCount() {
        return maxSemesterCount;
    }

    public void setMaxSemesterCount(int maxSemesterCount) {
        this.maxSemesterCount = maxSemesterCount;
    }
}
