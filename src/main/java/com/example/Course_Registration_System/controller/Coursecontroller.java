package com.example.Course_Registration_System.controller;

import com.example.Course_Registration_System.model.Course;
import com.example.Course_Registration_System.model.CourseRegistry;
import com.example.Course_Registration_System.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")

@RestController
public class Coursecontroller {
    @Autowired
    CourseService courseservice;

    @GetMapping("courses")
    public List<Course> availablecourse(){
        return courseservice.availablecourses();
    }

    @GetMapping("courses/enrolled")

    public List<CourseRegistry> enrolledstudents(){
        return courseservice.enrolledstudents();
    }

    @PostMapping("/courses/register")
    public String enrollcourse(@RequestParam String name, @RequestParam String emailId, @RequestParam  String coursename){
        courseservice.enrollcourse(name,emailId,coursename);
        return "Congragulations" + " " + name + " " + "Enrollment Succesfull for" + " " + coursename;
    }
}
