package com.wipro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.entity.Faculty;

public interface FacultyRepository extends JpaRepository<Faculty, Long> {

}