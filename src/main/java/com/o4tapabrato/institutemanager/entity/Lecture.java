package com.o4tapabrato.institutemanager.entity;

import com.o4tapabrato.institutemanager.entity.enums.LectureStatus;
import com.o4tapabrato.institutemanager.entity.enums.WorkingDays;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "lectures")
public class Lecture {

    @Id
    private ObjectId id;

    @Indexed
    private ObjectId courseId;

    @Indexed
    private ObjectId facultyId;

    private String topic;
    private Instant startAt;
    private Instant endAt;
    private int durationHours;

    @Indexed
    private LectureStatus status;

    private long attendanceCount = 0;

    @Indexed
    private WorkingDays day;

    //getters and setters
    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public ObjectId getCourseId() {
        return courseId;
    }

    public void setCourseId(ObjectId courseId) {
        this.courseId = courseId;
    }

    public ObjectId getFacultyId() {
        return facultyId;
    }

    public void setFacultyId(ObjectId facultyId) {
        this.facultyId = facultyId;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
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

    public LectureStatus getStatus() {
        return status;
    }

    public void setStatus(LectureStatus status) {
        this.status = status;
    }

    public long getAttendanceCount() {
        return attendanceCount;
    }

    public void setAttendanceCount(long attendanceCount) {
        this.attendanceCount = attendanceCount;
    }

    public int getDurationHours() {
        return durationHours;
    }

    public void setDurationHours(int durationHours) {
        this.durationHours = durationHours;
    }

    public WorkingDays getDay() {
        return day;
    }

    public void setDay(WorkingDays day) {
        this.day = day;
    }
}
