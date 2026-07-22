package com.o4tapabrato.institutemanager.entity;

import com.mongodb.lang.NonNull;
import com.o4tapabrato.institutemanager.entity.enums.UserStatus;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "users")
public abstract class UserEntity {

    @Id
    protected ObjectId id;

    @Indexed(unique = true)
    @NonNull
    protected String username;

    @Indexed(unique = true)
    @NonNull
    protected String emailId;

    protected String password;
    protected List<String> roles = new ArrayList<>();

    @Indexed
    private UserStatus status = UserStatus.PENDING;

    public void verifyUser() {
        this.status = UserStatus.VERIFIED;
    }

    public boolean isEnabled() {
        if(this.status == UserStatus.VERIFIED){
            return true;
        }
        return false;
    }

    public boolean isDisabled() {
        if(this.status != UserStatus.VERIFIED){
            return true;
        }
        return false;
    }

    public void rejectVerification() {
        this.status = UserStatus.REJECTED;
    }

    public ObjectId getId() {
        return id;
    }

    @NonNull
    public String getUsername() {
        return username;
    }

    public void setUsername(@NonNull String username) {
        this.username = username;
    }

    @NonNull
    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(@NonNull String emailId) {
        this.emailId = emailId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }

    public UserStatus getStatus() {
        return status;
    }

    public void setStatus(UserStatus status) {
        this.status = status;
    }
}
