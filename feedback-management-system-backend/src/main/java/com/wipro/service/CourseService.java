package com.wipro.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.entity.Course;
import com.wipro.repository.CourseRepository;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;
    public Course addCourse(Course course) {

        return courseRepository.save(course);
    }
    public List<Course> getAllCourses() {

        return courseRepository.findAll();
    }
    public Course updateCourse(Long id, Course updatedCourse) {

        Course course = courseRepository.findById(id).orElse(null);

        if (course != null) {

            course.setCourseCode(updatedCourse.getCourseCode());
            course.setTitle(updatedCourse.getTitle());
            course.setDescription(updatedCourse.getDescription());
            course.setDuration(updatedCourse.getDuration());

            return courseRepository.save(course);
        }

        return null;
    }
    public void deleteCourse(Long id) {

        courseRepository.deleteById(id);
    }
    public Course getCourseById(Long id) {

        return courseRepository
                .findById(id)
                .orElseThrow();
    }
   
}