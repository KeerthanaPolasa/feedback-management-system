package com.wipro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.wipro.entity.Attendance;
import com.wipro.service.AttendanceService;

@RestController
@RequestMapping("/api/attendance")

@CrossOrigin(origins = "http://localhost:4200")

public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;
    @PostMapping
    public Attendance markAttendance(
            @RequestBody Attendance attendance) {

        return attendanceService.markAttendance(attendance);

    }
    @GetMapping
    public List<Attendance> getAllAttendance() {

        return attendanceService.getAllAttendance();

    }

}