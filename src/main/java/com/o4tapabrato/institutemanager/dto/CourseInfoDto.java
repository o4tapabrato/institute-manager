package com.o4tapabrato.institutemanager.dto;

import com.o4tapabrato.institutemanager.entity.Course;
import org.bson.types.ObjectId;

//getter setters must be present !!! else jackson error will be there
public class CourseInfoDto {
    private String name;
    final private String id;
    private String description;
    private String imgUrl;

    public CourseInfoDto(ObjectId id, String name){
        this.id = id.toString();
        this.name = name;
    }

    public CourseInfoDto(Course course){
        this.id = course.getId().toString();
        this.name = course.getName();
        this.description = course.getDescription();
        this.imgUrl = course.getImageUrl();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }
}
