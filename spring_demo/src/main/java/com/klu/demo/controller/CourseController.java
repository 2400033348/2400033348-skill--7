package com.klu.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.klu.demo.model.Course;

@RestController
@RequestMapping("/courses")
public class CourseController {

    List<Course> list = new ArrayList<>();

    @PostMapping
    public String add(@RequestBody Course c) {
        list.add(c);
        return "Added";
    }

    @GetMapping
    public List<Course> getAll() {
        return list;
    }

    @GetMapping("/{id}")
    public Course getOne(@PathVariable int id) {
        return list.get(id);
    }
}