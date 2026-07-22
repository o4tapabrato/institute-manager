package com.o4tapabrato.institutemanager.entity;

import com.o4tapabrato.institutemanager.entity.enums.WorkingDays;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "attendance")
public class Attendance {

    @Id
    private ObjectId id;

    @Indexed
    private ObjectId studentId;

    @Indexed
    private ObjectId lectureId;

    @Indexed
    private WorkingDays day;

    private Instant attendedAt;


    //Getters and setters
    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public ObjectId getStudentId() {
        return studentId;
    }

    public void setStudentId(ObjectId studentId) {
        this.studentId = studentId;
    }

    public ObjectId getLectureId() {
        return lectureId;
    }

    public void setLectureId(ObjectId lectureId) {
        this.lectureId = lectureId;
    }

    public WorkingDays getDay() {
        return day;
    }

    public void setDay(WorkingDays day) {
        this.day = day;
    }

    public Instant getAttendedAt() {
        return attendedAt;
    }

    public void setAttendedAt(Instant attendedAt) {
        this.attendedAt = attendedAt;
    }
}
