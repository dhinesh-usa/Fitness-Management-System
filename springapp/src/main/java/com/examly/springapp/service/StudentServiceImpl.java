package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Student;
import com.examly.springapp.repository.StudentRepo;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepo studentRepo;

    public Student addStudent(Student student) {
        return studentRepo.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepo.findById(id).orElse(null);
    }

    public Student updateStudent(Long id, Student updatedStudent) {
        Student existing = studentRepo.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setStudentName(updatedStudent.getStudentName());
        existing.setEmail(updatedStudent.getEmail());
        existing.setPhoneNumber(updatedStudent.getPhoneNumber());
        existing.setAddress(updatedStudent.getAddress());

        return studentRepo.save(existing);
    }

    public Student getStudentByEmail(String email) {
        return studentRepo.findByEmailIgnoreCase(email).orElse(null);
    }
}
