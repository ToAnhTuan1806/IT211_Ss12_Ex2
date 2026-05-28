package com.example.ex2.controller;

import com.example.ex2.model.Course;
import com.example.ex2.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private static final Logger logger = LoggerFactory.getLogger(CourseController.class);

    private final CourseService courseService;

    @GetMapping
    public ResponseEntity<?> getAllCourses() {
        logger.info("Request đến method getAllCourses - endpoint GET /api/courses");

        try {
            return ResponseEntity.ok(courseService.getAllCourses());
        } catch (RuntimeException e) {
            logger.error("Lỗi RuntimeException tại getAllCourses: {}", e.getMessage());
            return ResponseEntity.internalServerError().body("Lỗi hệ thống");
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCourseById(@PathVariable Long id) {
        logger.info("Request đến method getCourseById - endpoint GET /api/courses/{}", id);

        try {
            Course course = courseService.getCourseById(id);

            if (course == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Không tìm thấy khóa học có id = " + id);
            }

            return ResponseEntity.ok(course);
        } catch (RuntimeException e) {
            logger.error("Lỗi RuntimeException tại getCourseById: {}", e.getMessage());
            return ResponseEntity.internalServerError().body("Lỗi hệ thống");
        }
    }

    @PostMapping
    public ResponseEntity<?> createCourse(@RequestBody Course course) {
        logger.info("Request đến method createCourse - endpoint POST /api/courses");

        try {
            Course createdCourse = courseService.createCourse(course);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdCourse);
        } catch (RuntimeException e) {
            logger.error("Lỗi RuntimeException tại createCourse: {}", e.getMessage());
            return ResponseEntity.internalServerError().body("Lỗi hệ thống");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable Long id, @RequestBody Course course) {
        logger.info("Request đến method updateCourse - endpoint PUT /api/courses/{}", id);

        try {
            Course updatedCourse = courseService.updateCourse(id, course);

            if (updatedCourse == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Không tìm thấy khóa học có id = " + id);
            }

            return ResponseEntity.ok(updatedCourse);
        } catch (RuntimeException e) {
            logger.error("Lỗi RuntimeException tại updateCourse: {}", e.getMessage());
            return ResponseEntity.internalServerError().body("Lỗi hệ thống");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long id) {
        logger.info("Request đến method deleteCourse - endpoint DELETE /api/courses/{}", id);

        try {
            boolean deleted = courseService.deleteCourse(id);

            if (!deleted) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Không tìm thấy khóa học có id = " + id);
            }

            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            logger.error("Lỗi RuntimeException tại deleteCourse: {}", e.getMessage());
            return ResponseEntity.internalServerError().body("Lỗi hệ thống");
        }
    }
}