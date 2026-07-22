package com.o4tapabrato.institutemanager.entity;

import com.o4tapabrato.institutemanager.entity.enums.EnrollmentStatus;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "enrollment_record")
@CompoundIndex(name = "unique_student_course_idx", def = "{'studentId': 1, 'courseId': 1}", unique = true)
public class EnrollmentRecord {

    @Id
    private ObjectId id;

    @Indexed
    private ObjectId studentId;

    @Indexed
    private ObjectId courseId;

    private Instant createdAt;

    private Instant grantedAt;

    private EnrollmentStatus status;

    private String grantedBy;

    public void grantEnrollment(String userName) {
        this.status = EnrollmentStatus.ACTIVE;
        this.grantedBy = userName;
        this.grantedAt = Instant.now();
    }

    public EnrollmentRecord(ObjectId studentId, ObjectId courseId) {
        this.createdAt = Instant.now();
        this.studentId = studentId;
        this.courseId = courseId;
        this.status = EnrollmentStatus.PENDING;
    }


    //getters and setters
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

    public ObjectId getCourseId() {
        return courseId;
    }

    public void setCourseId(ObjectId courseId) {
        this.courseId = courseId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public EnrollmentStatus getStatus() {
        return status;
    }

    public void setStatus(EnrollmentStatus status) {
        this.status = status;
    }

    public String getGrantedBy() {
        return grantedBy;
    }

    public void setGrantedBy(String grantedBy) {
        this.grantedBy = grantedBy;
    }

    public Instant getGrantedAt() {
        return grantedAt;
    }

    public void setGrantedAt(Instant grantedAt) {
        this.grantedAt = grantedAt;
    }

}
