package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Enrollment;
import com.examly.springapp.repository.EnrollmentRepo;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    @Autowired
    private EnrollmentRepo enrollmentRepo;

    public Enrollment addEnrollment(Enrollment enrollment) {
        return enrollmentRepo.save(enrollment);
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepo.findAll();
    }

    public Enrollment getEnrollmentById(Long id) {
        return enrollmentRepo.findById(id).orElse(null);
    }

    public Enrollment updateEnrollment(Long id, Enrollment enrollment) {
        Enrollment existing = getEnrollmentById(id);
        if (existing != null) {
            existing.setEnrollmentStatus(enrollment.getEnrollmentStatus());
            return enrollmentRepo.save(existing);
        }
        return null;
    }

    
    public void deleteEnrollment(Long id) {
        enrollmentRepo.deleteById(id);
    }
}
