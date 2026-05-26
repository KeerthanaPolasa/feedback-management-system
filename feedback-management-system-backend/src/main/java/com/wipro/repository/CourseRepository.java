package com.wipro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {

}