package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Course;
import com.examly.springapp.repository.CourseRepo;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepo courseRepo;

    public Course addCourse(Course course) {
        return courseRepo.save(course);
    }

    public List<Course> getAllCourses() {
        return courseRepo.findAll();
    }

    public Course getCourseById(Long id) {
        return courseRepo.findById(id).orElse(null);
    }

    public Course updateCourse(Long id, Course updatedCourse) {
        Course existing = getCourseById(id);
        if (existing != null) {
            existing.setCourseName(updatedCourse.getCourseName());
            existing.setDescription(updatedCourse.getDescription());
            existing.setDuration(updatedCourse.getDuration());
            existing.setPrice(updatedCourse.getPrice());
            existing.setLevel(updatedCourse.getLevel());
            existing.setInstructor(updatedCourse.getInstructor());
            return courseRepo.save(existing);
        }
        return null;
    }

    public List<Course> getCoursesByInstructor(Long instructorId) {
        return courseRepo.findByInstructor_InstructorId(instructorId);
    }

    public List<Course> getCoursesByLevel(String level) {
        return courseRepo.findByLevelIgnoreCase(level);
    }
}
