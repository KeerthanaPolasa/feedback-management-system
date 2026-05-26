package com.wipro.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.entity.Faculty;
import com.wipro.repository.FacultyRepository;

@Service
public class FacultyService {

    @Autowired
    private FacultyRepository facultyRepository;
    public Faculty addFaculty(Faculty faculty) {

        return facultyRepository.save(faculty);
    }
    public List<Faculty> getAllFaculty() {

        return facultyRepository.findAll();
    }
    public Faculty updateFaculty(Long id, Faculty updatedFaculty) {

        Faculty faculty = facultyRepository.findById(id).orElse(null);

        if (faculty != null) {

            faculty.setName(updatedFaculty.getName());
            faculty.setEmail(updatedFaculty.getEmail());
            faculty.setExpertise(updatedFaculty.getExpertise());

            return facultyRepository.save(faculty);
        }

        return null;
    }
    public void deleteFaculty(Long id) {

        facultyRepository.deleteById(id);
    }
}