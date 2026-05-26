package com.wipro.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.entity.TrainingProgram;
import com.wipro.repository.TrainingProgramRepository;

@Service
public class TrainingProgramService {

    @Autowired
    private TrainingProgramRepository trainingProgramRepository;
    public TrainingProgram addProgram(TrainingProgram program) {

        return trainingProgramRepository.save(program);
    }

    public List<TrainingProgram> getAllPrograms() {

        return trainingProgramRepository.findAll();
    }

    public void deleteProgram(Long id) {

        trainingProgramRepository.deleteById(id);
    }
}