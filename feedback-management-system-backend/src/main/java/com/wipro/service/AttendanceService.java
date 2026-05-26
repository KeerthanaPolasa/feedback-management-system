package com.wipro.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.entity.Attendance;
import com.wipro.repository.AttendanceRepository;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    // Save Attendance
    public Attendance markAttendance(Attendance attendance) {

        return attendanceRepository.save(attendance);

    }

    // Get All Attendance
    public List<Attendance> getAllAttendance() {

        return attendanceRepository.findAll();

    }

}