package com.wipro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.entity.Attendance;

public interface AttendanceRepository
        extends JpaRepository<Attendance, Long> {

}