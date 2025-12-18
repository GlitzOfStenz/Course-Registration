package com.example.Course_Registration_System.model;

import jakarta.persistence.*;

@Entity
@Table(name = "CourseRegistry")
public class CourseRegistry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String emailId;

    public CourseRegistry() {
    }

    private String coursename;

    public CourseRegistry(String name, String emailId, String coursename) {
        this.name = name;
        this.emailId = emailId;
        this.coursename = coursename;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getCoursename() {
        return coursename;
    }

    public void setCoursename(String coursename) {
        this.coursename = coursename;
    }
}
