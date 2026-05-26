package com.wipro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.wipro.entity.TrainingProgram;
import com.wipro.service.TrainingProgramService;

@RestController
@RequestMapping("/api/programs")
public class TrainingProgramController {

    @Autowired
    private TrainingProgramService trainingProgramService;

    @PostMapping
    public TrainingProgram addProgram(@RequestBody TrainingProgram program) {

        return trainingProgramService.addProgram(program);
    }

    @GetMapping
    public List<TrainingProgram> getAllPrograms() {

        return trainingProgramService.getAllPrograms();
    }

    @DeleteMapping("/{id}")
    public String deleteProgram(@PathVariable Long id) {

        trainingProgramService.deleteProgram(id);

        return "Program deleted successfully";
    }
}