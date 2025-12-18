package com.example.Course_Registration_System.service;

import com.example.Course_Registration_System.model.Course;
import com.example.Course_Registration_System.model.CourseRegistry;
import com.example.Course_Registration_System.repository.CourseRegistryRepo;
import com.example.Course_Registration_System.repository.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class CourseService {

    @Autowired
    CourseRepo courserepo;

    public List<Course> availablecourses(){
        return courserepo.findAll();
    }
    @Autowired
    CourseRegistryRepo courseregistryrepo;
    public List<CourseRegistry> enrolledstudents(){
        return courseregistryrepo.findAll();
    }

    public void enrollcourse(String name,String emailId,String coursename){
        CourseRegistry courseregistry=new CourseRegistry(name,emailId,coursename);
        courseregistryrepo.save(courseregistry);
    }
}
