package com.wipro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.wipro.entity.Course;
import com.wipro.service.CourseService;

@RestController
@RequestMapping("/api/courses")

@CrossOrigin(
    origins = "http://localhost:4200"
)

public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping
    public List<Course> getAllCourses() {

        return courseService.getAllCourses();
    }

    @PostMapping
    public Course addCourse(
            @RequestBody Course course) {

        return courseService.addCourse(course);
    }

    @GetMapping("/{id}")
    public Course getCourseById(
            @PathVariable Long id) {

        return courseService.getCourseById(id);
    }

    @PutMapping("/{id}")
    public Course updateCourse(
            @PathVariable Long id,
            @RequestBody Course course) {

        return courseService.updateCourse(id, course);
    }

    @DeleteMapping("/{id}")
    public void deleteCourse(
            @PathVariable Long id) {

        courseService.deleteCourse(id);
    }
}