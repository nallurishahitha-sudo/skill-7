package com.klu.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.klu.model.Course;
import com.klu.repository.CourseRepository;

@Service
public class CourseService {

    private final CourseRepository repo;

    public CourseService(CourseRepository repo) {
        this.repo = repo;
    }

    public Course addCourse(Course c) { return repo.save(c); }

    public List<Course> getAllCourses() { return repo.findAll(); }

    public Optional<Course> getCourseById(Long id) { return repo.findById(id); }

    public Course updateCourse(Long id, Course c) {
        Course existing = repo.findById(id).orElseThrow();
        existing.setTitle(c.getTitle());
        existing.setDuration(c.getDuration());
        existing.setFee(c.getFee());
        return repo.save(existing);
    }

    public void deleteCourse(Long id) { repo.deleteById(id); }
}
