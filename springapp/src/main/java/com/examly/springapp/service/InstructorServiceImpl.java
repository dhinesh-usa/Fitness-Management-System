package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.examly.springapp.model.Instructor;
import com.examly.springapp.repository.InstructorRepo;

@Service
public class InstructorServiceImpl implements InstructorService {

    @Autowired
    private InstructorRepo instructorRepo;

    @Transactional
    public Instructor addInstructor(Instructor instructor) {
        if (instructor.getCourses() != null) {
            instructor.getCourses().forEach(course -> course.setInstructor(instructor));
        }
        return instructorRepo.save(instructor);
    }

    public List<Instructor> getAllInstructors() {
        return instructorRepo.findAll();
    }

    public Instructor getInstructorById(Long id) {
        return instructorRepo.findById(id).orElse(null);
    }

    @Transactional
    public Instructor updateInstructor(Long id, Instructor instructor) {
        Instructor existing = getInstructorById(id);
        if (existing != null) {
            existing.setInstructorName(instructor.getInstructorName());
            existing.setEmail(instructor.getEmail());
            existing.setSpecialization(instructor.getSpecialization());
            existing.setPhoneNumber(instructor.getPhoneNumber());
            if (instructor.getCourses() != null) {
                instructor.getCourses().forEach(course -> course.setInstructor(existing));
                existing.setCourses(instructor.getCourses());
            }
            return instructorRepo.save(existing);
        }
        return null;
    }

    public void deleteInstructor(Long id) {
        instructorRepo.deleteById(id);
    }

    public List<Instructor> getInstructorsBySpecialization(String specialization) {
        return instructorRepo.findBySpecializationIgnoreCase(specialization);
    }
}
