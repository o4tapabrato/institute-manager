package com.o4tapabrato.institutemanager.entity;

import com.o4tapabrato.institutemanager.entity.enums.SemesterStatus;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "semester")
@CompoundIndex(name = "unique_semester_per_degree_session", def = "{'degreeId': 1, 'semesterNumber': 1, 'session': 1}", unique = true)
public class Semester {

    @Id
    private ObjectId id;

    @Indexed
    private ObjectId degreeId;

    @Indexed
    private Integer semesterNumber;

    @Indexed
    private String session;

    private Instant startAt;

    private Instant endAt;

    private ObjectId createdBy;

    private Instant createdAt;

    private ObjectId lastUpdatedBy;

    private Instant lastUpdatedAt;

    @Indexed
    private SemesterStatus status;

    //getters and setters

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public ObjectId getDegreeId() {
        return degreeId;
    }

    public void setDegreeId(ObjectId degreeId) {
        this.degreeId = degreeId;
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

    public SemesterStatus getStatus() {
        return status;
    }

    public void setStatus(SemesterStatus status) {
        this.status = status;
    }

    public Integer getSemesterNumber() {
        return semesterNumber;
    }

    public void setSemesterNumber(int semesterNumber) {
        this.semesterNumber = semesterNumber;
    }

    public String getSession() {
        return session;
    }

    public void setSession(String session) {
        this.session = session;
    }
}
