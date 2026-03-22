package com.klu.demo.repoistory;

import java.util.*;
import org.springframework.stereotype.Repository;
import com.klu.demo.model.Course;

@Repository
public class CourseRepository {

    List<Course> list = new ArrayList<>();

    public String addCourse(Course c) {
        list.add(c);
        return "Added";
    }

    public List<Course> getAll() {
        return list;
    }
}