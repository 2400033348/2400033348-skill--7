package com.klu.demo.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.klu.demo.model.Course;
import com.klu.demo.repoistory.CourseRepository;

@Service
public class CourseService {

    private final CourseRepository repo;

    public CourseService(CourseRepository repo) {
        this.repo = repo;
    }

    public String add(Course c) {
        return repo.addCourse(c);
    }

    public List<Course> getAll() {
        return repo.getAll();
    }
}