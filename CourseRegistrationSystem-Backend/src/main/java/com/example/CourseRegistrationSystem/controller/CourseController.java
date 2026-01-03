package com.example.CourseRegistrationSystem.controller;

import com.example.CourseRegistrationSystem.model.Course;
import com.example.CourseRegistrationSystem.model.CourseRegistry;
import com.example.CourseRegistrationSystem.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = {
        "http://localhost:5500",
        "http://127.0.0.1:5500"
})
public class CourseController {
    @Autowired
    CourseService courseService;

    @GetMapping("/courses")
    public List<Course> availableCourses(){
        return courseService.availablecourses();
    }

    @GetMapping ("/courses/enrolled")
    public List<CourseRegistry> enrolledStudents (){
        return courseService.enrolledStudents();
    }

    @PostMapping ("/courses/register")
    public String enrollCourse(@RequestParam("name") String name,
                               @RequestParam("emailId") String emailId,
                               @RequestParam("courseName") String coureName){

        courseService.enrollCourse (name, emailId, coureName);
        return "Congratulations!! "+name+" Enrollment  Successful for "+coureName;

    }
}

