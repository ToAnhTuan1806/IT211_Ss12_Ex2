package com.example.ex2.service.impl;

import com.example.ex2.model.Course;
import com.example.ex2.service.CourseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    private static final Logger logger = LoggerFactory.getLogger(CourseServiceImpl.class);

    private final List<Course> courses = new ArrayList<>();
    private Long nextId = 1L;

    public CourseServiceImpl() {
        courses.add(new Course(nextId++, "Java Backend", "Rikkei Academy", 40, 3000000.0));
        courses.add(new Course(nextId++, "Spring Boot", "Nguyen Van A", 35, 3500000.0));
    }

    @Override
    public List<Course> getAllCourses() {
        return courses;
    }

    @Override
    public Course getCourseById(Long id) {
        Course course = courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (course == null) {
            logger.warn("Không tìm thấy Course với id = {}", id);
        }

        return course;
    }

    @Override
    public Course createCourse(Course course) {
        course.setId(nextId++);
        courses.add(course);

        logger.info("Tạo mới khóa học thành công: {}", course);

        return course;
    }

    @Override
    public Course updateCourse(Long id, Course course) {
        Course existingCourse = getCourseById(id);

        if (existingCourse == null) {
            return null;
        }

        existingCourse.setCourseName(course.getCourseName());
        existingCourse.setInstructor(course.getInstructor());
        existingCourse.setDurationHours(course.getDurationHours());
        existingCourse.setFee(course.getFee());

        logger.info("Cập nhật khóa học thành công: {}", existingCourse);

        return existingCourse;
    }

    @Override
    public boolean deleteCourse(Long id) {
        Course existingCourse = getCourseById(id);

        if (existingCourse == null) {
            return false;
        }

        courses.remove(existingCourse);
        return true;
    }
}