package com.example.sesson3.repository;

import com.example.sesson3.model.entity.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseRepository {

    private final List<Course> courses = new ArrayList<>();

    public CourseRepository() {
        courses.add(new Course(1, "Java Core", "OPEN", 1));
        courses.add(new Course(2, "Spring Boot", "OPEN", 2));
    }

    public List<Course> findAll() {
        return courses;
    }
}
