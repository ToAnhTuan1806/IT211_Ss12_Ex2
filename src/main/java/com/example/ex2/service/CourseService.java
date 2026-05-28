package com.example.ex2.service;

import com.example.ex2.model.Course;

import java.util.List;

public interface CourseService {
    List<Course> getAllCourses();

    Course getCourseById(Long id);

    Course createCourse(Course course);

    Course updateCourse(Long id, Course course);

    boolean deleteCourse(Long id);
}