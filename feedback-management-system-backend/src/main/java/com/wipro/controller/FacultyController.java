package com.wipro.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.wipro.entity.Faculty;
import com.wipro.service.FacultyService;

@RestController
@RequestMapping("/api/faculty")

@CrossOrigin(origins = "http://localhost:4200")

public class FacultyController {

    @Autowired
    private FacultyService facultyService;

    @PostMapping
    public Faculty addFaculty(
            @RequestBody Faculty faculty
    ) {

        return facultyService.addFaculty(faculty);
    }

    @GetMapping
    public List<Faculty> getAllFaculty() {

        return facultyService.getAllFaculty();
    }

    @PutMapping("/{id}")

    public Faculty updateFaculty(
            @PathVariable Long id,
            @RequestBody Faculty faculty
    ) {

        return facultyService
                .updateFaculty(id, faculty);
    }

    @DeleteMapping("/{id}")

    public void deleteFaculty(
            @PathVariable Long id
    ) {

        facultyService.deleteFaculty(id);
    }
}